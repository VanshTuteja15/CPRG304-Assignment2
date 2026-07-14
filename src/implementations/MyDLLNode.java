package implementations;


/**
 * @author Parneet Kaur
 * @param <E>
 */
public class MyDLLNode<E> {
	private E element;
	private MyDLLNode<E> next;
	private MyDLLNode<E> prev;
	
	
	public MyDLLNode(E element) {		
		this.element = element;
		next = prev = null;
	}
	
	public E getElement() {
		return this.element;
	}
	
	public void setElement(E element) {
		this.element = element;
	}

	public MyDLLNode<E> getNext() {
		return this.next;
	}
	
	public MyDLLNode<E> getPrev(){
		return this.prev;
	}

	public void setNext(MyDLLNode<E> next) {
		this.next = next;
	}

	public void setPrev(MyDLLNode<E> prev) {
		this.prev = prev;
	}
	
}
