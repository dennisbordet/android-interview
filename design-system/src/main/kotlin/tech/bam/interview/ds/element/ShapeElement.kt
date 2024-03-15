package tech.bam.interview.ds.element

sealed interface ShapeElement {
    data class Circle(val name: String) : ShapeElement
    data class Square(val name: String) : ShapeElement
}
