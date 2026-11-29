
class Node:
    def __init__(self, data):
        self.data = data
        self.next = None


class Stack:
    def __init__(self):
        self.top = None

    # Insert element into stack
    def push(self, value):
        node = Node(value)
        node.next = self.top
        self.top = node

    # Remove element from stack
    def pop(self):
        if self.top is None:
            print("Stack Underflow")
        else:
            value = self.top.data
            self.top = self.top.next
            print("Popped:", value)

    # Display stack elements
    def display(self):
        cur = self.top
        print("Top -> ", end="")

        while cur:
            print(cur.data, end=" -> ")
            cur = cur.next

        print("None")


# Main program
s = Stack()

s.push(10)
s.push(20)
s.push(30)

s.display()

s.pop()

s.display()
