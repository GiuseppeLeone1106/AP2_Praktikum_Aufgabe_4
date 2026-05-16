import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import java.lang.IndexOutOfBoundsException

class ListlikeTest {

    private lateinit var list: Listlike

    @BeforeEach
    fun setUp() {
        list = LinkedList()
    }

    @Test
    @DisplayName("addFirst should add elements to the beginning")
    fun addFirstShouldAddElementsToBeginning() {
        list.addFirst("A")
        Assertions.assertEquals("A", list.getFirst())
    }

    @Test
    @DisplayName("getFirst should throw NoSuchElementException if the list is empty")
    fun getFirstThrowsIfListIsEmpty() {
        Assertions.assertThrows(NoSuchElementException::class.java, list::getFirst)
    }

    @Test
    @DisplayName("addFirst should keep adding in front of the list")
    fun addFirstShouldKeepAddingInFrontOfTheList() {
        list.addFirst("A")
        list.addFirst("B")
        list.addFirst("C")

        Assertions.assertEquals("C", list.get(0))
        Assertions.assertEquals("B", list.get(1))
        Assertions.assertEquals("A", list.get(2))
    }

    @Test
    @DisplayName("new list should be empty")
    fun newListShouldBeEmpty() {
        Assertions.assertTrue(list.isEmpty())
    }

    @Test
    @DisplayName("size of new list should be 0")
    fun sizeOfNewListShouldBeZero() {
        Assertions.assertEquals(0, list.size())
    }

    @Test
    @DisplayName("size returns number of elements")
    fun sizeReturnsNumberOfElements() {
        for (i in 0..99) {
            list.addFirst(i.toString())
        }
        Assertions.assertEquals(100, list.size())
    }

    @Test
    @DisplayName("removeFirst should remove and return the first element")
    fun removeFirstShouldRemoveAndReturnFirstElement() {
        list.addFirst("A")
        list.addFirst("B")

        Assertions.assertEquals("B", list.removeFirst())
        Assertions.assertEquals("A", list.removeFirst())
    }

    @Test
    @DisplayName("removeFirst should throw NoSuchElementException if the list is empty")
    fun removeFirstThrowsIfListIsEmpty() {
        Assertions.assertThrows(NoSuchElementException::class.java, list::removeFirst)
    }

    @Test
    @DisplayName("addLast should add elements to the end")
    fun addLastShouldAddElementsToEnd() {
        list.addLast("A")
        list.addLast("B")
        list.addLast("C")

        Assertions.assertEquals("A", list.get(0))
        Assertions.assertEquals("B", list.get(1))
        Assertions.assertEquals("C", list.get(2))
    }

    @Test
    @DisplayName("get should throw IndexOutOfBoundsException for invalid indices")
    fun getShouldThrowExceptionForInvalidIndices() {
        list.addFirst("A")
        Assertions.assertThrows(IndexOutOfBoundsException::class.java) { list.get(-1) }
        Assertions.assertThrows(IndexOutOfBoundsException::class.java) { list.get(1) }
    }

    @Test
    @DisplayName("contains should correctly identify present and absent elements")
    fun containsShouldIdentifyElements() {
        list.addFirst("A")
        list.addFirst("B")
        list.addFirst("C")

        Assertions.assertTrue(list.contains("A"))
        Assertions.assertTrue(list.contains("B"))
        Assertions.assertTrue(list.contains("C"))
        Assertions.assertFalse(list.contains("D"))
    }

    @Test
    @DisplayName("removeAtIndex should remove and return element at given position")
    fun removeAtIndexBasicOperation() {
        list.addFirst("A")
        list.addFirst("B")
        list.addFirst("C")

        Assertions.assertEquals("B", list.removeAtIndex(1))
        Assertions.assertEquals(2, list.size())
        Assertions.assertEquals("C", list.get(0))
        Assertions.assertEquals("A", list.get(1))

        Assertions.assertEquals("A", list.removeAtIndex(1))
        Assertions.assertEquals(1, list.size())
        Assertions.assertEquals("C", list.getFirst())
    }

    @Test
    @DisplayName("removeAtIndex should throw IndexOutOfBoundsException for invalid indices")
    fun removeAtIndexInvalidIndices() {
        list.addFirst("A")

        Assertions.assertThrows(IndexOutOfBoundsException::class.java) { list.removeAtIndex(-1) }
        Assertions.assertThrows(IndexOutOfBoundsException::class.java) { list.removeAtIndex(1) }

        Assertions.assertEquals(1, list.size())
    }
}