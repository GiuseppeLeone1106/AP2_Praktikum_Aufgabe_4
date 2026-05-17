class Node(val data: String) {
    var next: Node? = null
}

class LinkedList : Listlike {
    var head: Node? = null
    override fun addFirst(data: String) {
        val newNode = Node(data)
        newNode.next = head
        head = newNode

        //O(1)
    }
    override fun getFirst(): String  {
        if (head == null) throw NoSuchElementException()
        return head!!.data
        //O(1)
    }

    override fun addLast(data: String) {
        val newNode = Node(data)
        if (head == null) {
            head = newNode
        } else {
            var current = head
            while (current?.next != null) {
                current = current.next
            }
            current?.next = newNode
        }
        //O(n)
    }

    override fun removeFirst(): String  {
        val first = head ?: throw NoSuchElementException()
        head = first.next
        return first.data
        //O(1)
    }

    override fun size(): Int {
        var count = 0
        var current = head
        while (current != null) {
            count++
            current = current.next
        }
        return count
        //O(n)
    }

    override fun contains(data: String): Boolean  {

        var current = head
        while (current != null) {
            if (current.data == data) {
                return true
            }
            current = current.next
        }
        return false
        //O(n)
    }

    override fun isEmpty(): Boolean {
        return head == null
        //O(1)
    }

    override fun get(index: Int): String  {
        if (index < 0 || index >= size()) {
            throw IndexOutOfBoundsException("Index: $index")
        }

        var current = head
        for (i in 0 until index) {
            current = current?.next
        }
        return current?.data ?: throw IndexOutOfBoundsException("Index: $index")
        //O(n)
    }

    override fun removeAtIndex(index: Int): String {
        if (index < 0 || index >= size()) {
            throw IndexOutOfBoundsException("Index: $index")
        }
        if (index == 0) {
            val data = head!!.data
            head = head?.next
            return data
        }
        var current = head
        for (i in 0 until index - 1) {
            current = current?.next
        }
        val removedData = current?.next?.data ?: throw IndexOutOfBoundsException("Index: $index")
        current?.next = current?.next?.next
        return removedData
        //O(n)
    }

}