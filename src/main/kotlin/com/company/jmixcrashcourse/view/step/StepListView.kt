package com.company.jmixcrashcourse.view.step

import com.company.jmixcrashcourse.entity.Step
import com.company.jmixcrashcourse.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.*


@Route(value = "steps", layout = MainView::class)
@ViewController(id = "Step.list")
@ViewDescriptor(path = "step-list-view.xml")
@LookupComponent("stepsDataGrid")
@DialogMode(width = "64em")
class StepListView : StandardListView<Step>() {
}