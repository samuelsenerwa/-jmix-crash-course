package com.company.jmixcrashcourse.view.user

import com.company.jmixcrashcourse.entity.OnboardingStatus
import com.company.jmixcrashcourse.entity.Step
import com.company.jmixcrashcourse.entity.User
import com.company.jmixcrashcourse.entity.UserStep
import com.company.jmixcrashcourse.view.main.MainView
import com.vaadin.flow.component.ClickEvent
import com.vaadin.flow.component.Component
import com.vaadin.flow.component.button.Button
import com.vaadin.flow.component.checkbox.Checkbox
import com.vaadin.flow.component.combobox.ComboBox
import com.vaadin.flow.component.html.Span
import com.vaadin.flow.component.notification.Notification
import com.vaadin.flow.component.notification.NotificationVariant
import com.vaadin.flow.component.textfield.PasswordField
import com.vaadin.flow.data.renderer.ComponentRenderer
import com.vaadin.flow.data.renderer.Renderer
import com.vaadin.flow.router.Route
import io.jmix.core.DataManager
import io.jmix.core.EntityStates
import io.jmix.flowui.Notifications
import io.jmix.flowui.UiComponents
import io.jmix.flowui.component.select.JmixSelect
import io.jmix.flowui.component.textfield.TypedTextField
import io.jmix.flowui.model.CollectionContainer
import io.jmix.flowui.model.CollectionPropertyContainer
import io.jmix.flowui.model.DataContext
import io.jmix.flowui.model.InstanceContainer
import io.jmix.flowui.view.*
import io.jmix.flowui.view.Target
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.security.crypto.password.PasswordEncoder
import java.time.LocalDate
import java.util.*

@Route(value = "users/:id", layout = MainView::class)
@ViewController(id = "User.detail")
@ViewDescriptor(path = "user-detail-view.xml")
@EditedEntityContainer("userDc")
open class UserDetailView : StandardDetailView<User>() {
    @Autowired
    private lateinit var uiComponents: UiComponents

    @ViewComponent
    private lateinit var usernameField: TypedTextField<String>

    @ViewComponent
    private lateinit var passwordField: PasswordField

    @ViewComponent
    private lateinit var confirmPasswordField: PasswordField

    @ViewComponent
    private lateinit var timeZoneField: ComboBox<String>

    @ViewComponent
    private lateinit var messageBundle: MessageBundle

    @Autowired
    private lateinit var notifications: Notifications

    @Autowired
    private lateinit var entityStates: EntityStates

    @Autowired
    private lateinit var passwordEncoder: PasswordEncoder

    private var newEntity = false

    @Autowired
    private val dataManager: DataManager? = null

    @ViewComponent
    private val dataContext: DataContext? = null

    @ViewComponent
    private val stepsDc: CollectionPropertyContainer<UserStep?>? = null

    @ViewComponent
    private lateinit var onboardingStatusField: JmixSelect<OnboardingStatus>

    @Subscribe
    fun onInit(event: InitEvent) {
        timeZoneField.setItems(listOf(*TimeZone.getAvailableIDs()))
    }

    @Subscribe
    fun onInitEntity(event: InitEntityEvent<User>) {
        usernameField.isReadOnly = false
        passwordField.isVisible = true
        confirmPasswordField.isVisible = true

        val user = event.entity
        user.setOnboardingStatus(OnboardingStatus.NOT_STARTED)
    }

    @Subscribe
    fun onReady(event: ReadyEvent) {
        if (entityStates.isNew(editedEntity)) {
            usernameField.focus()
        }
    }

    @Subscribe
    fun onValidation(event: ValidationEvent) {
        if (entityStates.isNew(editedEntity)
                && !Objects.equals(passwordField.value, confirmPasswordField.value)) {
            event.errors.add(messageBundle.getMessage("passwordsDoNotMatch"))
        }
    }

    @Supply(to = "stepsDataGrid.completed", subject = "renderer")
    private fun stepsDataGridCompletedRenderer(): Renderer<UserStep> {
        return ComponentRenderer { userStep ->
            val checkbox = uiComponents.create(Checkbox::class.java)
            checkbox.value = userStep.completedDate != null
            checkbox.addValueChangeListener { e ->
                if (userStep.completedDate == null) {
                    userStep.completedDate = LocalDate.now()
                } else {
                    userStep.completedDate = null
                }
            }
            checkbox
        }
    }

    @Subscribe(id = "stepsDc", target = Target.DATA_CONTAINER)
    fun onStepsDcCollectionChange(event: CollectionContainer.CollectionChangeEvent<UserStep>) {
        updateOnboardingStatus()
    }

    @Subscribe(id = "stepsDc", target = Target.DATA_CONTAINER)
    fun onStepsDcItemPropertyChange(event: InstanceContainer.ItemPropertyChangeEvent<UserStep>) {
        updateOnboardingStatus()
    }

    private fun updateOnboardingStatus() {
        val user = getEditedEntity()

        val completedCount = if (user.steps == null) 0L else
            user.steps.stream()
                .filter { us -> us.completedDate != null }
                .count()
        if (completedCount == 0L) {
            user.setOnboardingStatus(OnboardingStatus.NOT_STARTED)
        } else if (completedCount == user.steps.size.toLong()) {
            user.setOnboardingStatus(OnboardingStatus.COMPLETED)
        } else {
            user.setOnboardingStatus(OnboardingStatus.IN_PROGRESS)
        }
    }


    @Subscribe
    fun onBeforeSave(event: BeforeSaveEvent) {
        if (entityStates.isNew(editedEntity)) {
            editedEntity.password = passwordEncoder.encode(passwordField.value)

            newEntity = true
        }
    }

    @Subscribe
    fun onAfterSave(event: AfterSaveEvent) {
        if (newEntity) {
            notifications.create(messageBundle.getMessage("noAssignedRolesNotification"))
                .withThemeVariant(NotificationVariant.LUMO_WARNING)
                .withPosition(Notification.Position.TOP_END)
                .show()

            newEntity = false
        }
    }

    @Subscribe("generateButton")
    fun onGenerateButtonClick(event: ClickEvent<Button?>?) {
        val user = getEditedEntity()

        if (user.joiningDate == null) {
            notifications.create("Cannot generate steps for user without 'Joining date'")
                .show()
            return
        }

        val steps: MutableList<Step> = dataManager!!.load(Step::class.java)
            .query("select s from Step s order by s.sortValue asc")
            .list()

        for (step in steps) {
            if (stepsDc!!.getItems().stream().noneMatch { userStep: UserStep? -> userStep!!.step == step }) {
                val userStep = dataContext!!.create(UserStep::class.java)
                userStep.user = user
                userStep.step = step
                userStep.dueDate = user.joiningDate!!.plusDays(step.duration!!.toLong())
                userStep.sortValue = step.sortValue
                stepsDc.getMutableItems().add(userStep)
            }
        }
    }
}