package com.company.jmixcrashcourse.view.department

import com.company.jmixcrashcourse.entity.Department
import com.company.jmixcrashcourse.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.*


@Route(value = "departments", layout = MainView::class)
@ViewController(id = "Department.list")
@ViewDescriptor(path = "department-list-view.xml")
@LookupComponent("departmentsDataGrid")
@DialogMode(width = "64em")
class DepartmentListView : StandardListView<Department>() {
}