package com.company.jmixcrashcourse.view.userstep

import com.company.jmixcrashcourse.entity.UserStep
import com.company.jmixcrashcourse.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.EditedEntityContainer
import io.jmix.flowui.view.StandardDetailView
import io.jmix.flowui.view.ViewController
import io.jmix.flowui.view.ViewDescriptor

@Route(value = "userSteps/:id", layout = MainView::class)
@ViewController(id = "UserStep.detail")
@ViewDescriptor(path = "user-step-detail-view.xml")
@EditedEntityContainer("userStepDc")
class UserStepDetailView : StandardDetailView<UserStep>() {
}
