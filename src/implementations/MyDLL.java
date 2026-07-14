package implementations;
import java.lang.reflect.Array;

import utilities.Iterator;
import utilities.ListADT;

/**
 * @author Parneet Kaur
 * @param <E>
 */
public class MyDLL<E> implements ListADT<E> {
	
	private MyDLLNode<E> head;
	private MyDLLNode<E> tail;
	private int size;
	
	public MyDLL() {
		this.head = null;
		this.tail = null;
		this.size = 0;
	}

	@Override
	public Iterator<E> iterator() {
		return new Iterator<E>(head);
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public void clear() {
		head = null;
		tail = null;
		size = 0;
	}

	@Override
	public boolean add(int index, E toAdd) throws NullPointerException, IndexOutOfBoundsException {
		if(toAdd == null) throw new NullPointerException();
		if(index < 0 || index > size) throw new IndexOutOfBoundsException();
		
		MyDLLNode<E> newNode = new MyDLLNode<>(toAdd);
		
		if(size == index) { //  place the 'size == index' first, to avoid NullPointerException while the list is empty(head -> null)
			return add(toAdd);
		} else if(0 == index) {
			head.setPrev(newNode);
			newNode.setNext(head);
			head = newNode;
		} else {
//			MyDLLNode<E> current = head; // the position of the node to be inserted
//			for(int i = 0; i < index; i++) {
//				current = current.getNext();
//			}
			MyDLLNode<E> current = getNode(index);
			
			MyDLLNode<E> prev = current.getPrev();// the previous position of the node of the position to be inserted
			
			current.setPrev(newNode);
			newNode.setPrev(prev);
			prev.setNext(newNode);
			newNode.setNext(current);
		}
		
		size ++;
		return true;
	}

	@Override
	public boolean add(E toAdd) throws NullPointerException {
		if(toAdd == null) throw new NullPointerException();
		
		MyDLLNode<E> newNode = new MyDLLNode<>(toAdd);
		
		if(isEmpty()) {
			head = newNode;
			tail = newNode;
		}else {
			tail.setNext(newNode);
			newNode.setPrev(tail);
			tail = newNode;
		}
		
		size++;
		return true;
	}

	
	@Override
	public boolean addAll(ListADT<? extends E> toAdd) throws NullPointerException {
		if(toAdd == null) throw new NullPointerException();
		
		Iterator<? extends E> it = toAdd.iterator();
		while(it.hasNext()) {
			add(it.next());
		}
		
		return true;
	}

	
	@Override
	public E get(int index) throws IndexOutOfBoundsException {
		if(index < 0 || index >= size) throw new IndexOutOfBoundsException();
		return getNode(index).getElement();
	}

	
	@Override
	public E remove(int index) throws IndexOutOfBoundsException {
		if(index < 0|| index >= size) throw new IndexOutOfBoundsException();
		
		return unlink(getNode(index));
		
		
		
//		E ele = null;
//	    if (index == 0) {
//	        ele = head.getElement();
//	        head = head.getNext(); 
//	        if (head == null) {
//	            tail = null; 
//	        } else {
//	            head.setPrev(null); 
//	        }
//	    } else if (index == size - 1) {
//	        ele = tail.getElement();
//	        tail = tail.getPrev(); 
//	        tail.setNext(null);  
//	    }  else {
//	        MyDLLNode<E> target = getNode(index);
//	        ele = target.getElement();
//	        
//	        MyDLLNode<E> prevNode = target.getPrev();
//	        MyDLLNode<E> nextNode = target.getNext();
//	        
//	        prevNode.setNext(nextNode);
//	        nextNode.setPrev(prevNode);
//	    }
	}

	
	@Override
	public E remove(E toRemove) throws NullPointerException {
		if(toRemove == null) throw new NullPointerException();
		
		MyDLLNode<E> current = head;
//		E ele = null;
		
		while(current != null) {
			if(toRemove.equals(current.getElement())) {
//				ele = current.getElement();
//				break;
				return unlink(current);
			}
			
			current = current.getNext();
		}
		
		return null;
	}

	
	/**
	 * Replaces the element at the specified position in this list with the
	 * specified element.
	 * 
	 * @param index    The index of the element to replace.
	 * @param toChange Element to be stored at the specified position.
	 * @return The element previously at the specified position.
	 * @throws NullPointerException      If the specified element is
	 *                                   <code>null</code> and the list
	 *                                   implementation does not support having
	 *                                   <code>null</code> elements.
	 * @throws IndexOutOfBoundsException If the index is out of range: i.e.
	 *                                   (<code>index < 0 || index >= size()</code>).
	 */
	@Override
	public E set(int index, E toChange) throws NullPointerException, IndexOutOfBoundsException {
		if(toChange == null) throw new NullPointerException();
		
		if(index < 0 || index >= size) throw new IndexOutOfBoundsException();
		
		MyDLLNode<E> setNode = getNode(index); //get the target node
		
		E ele = setNode.getElement();// store the element to be returned
		
		setNode.setElement(toChange);
		
		return ele;
	}

	
	@Override
	public boolean isEmpty() {
//		return (head == null && tail == null);
		return size == 0;
	}

	
	@Override
	public boolean contains(E toFind) throws NullPointerException {
		if(toFind == null) throw new NullPointerException();
		
		MyDLLNode<E> current = head;
		
		while(current != null) {
			if(toFind.equals(current.getElement())) {
				return true;
			}
			
			current = current.getNext(); // apply DDL feature ---- O(N)
		}
		
		return false;
	}

	/**
	 * uses REFLECTION to construct an array with the same type of toHold if toHold.length < this.size 
	 */
	@SuppressWarnings("unchecked")
	@Override
	public E[] toArray(E[] toHold) throws NullPointerException {
		if (toHold == null) throw new NullPointerException();

	  
	    if (toHold.length < size) {
	        toHold = (E[]) Array.newInstance(toHold.getClass().getComponentType(), size);
	    }

	    
	    int i = 0;
	    MyDLLNode<E> current = head;
	    while (current != null) {
	        toHold[i] = current.getElement();
	        current = current.getNext();
	        i++;
	    }

	    //follows the rule of java.util.List
	    if (toHold.length > size) {
	        toHold[size] = null;
	    }

	    return toHold;
	}

	
	/**
	 * Avoids using nested loops keeping the time complexity at O(N).
	 */
	@Override
	public Object[] toArray() {
		Object[] arr = new Object[size];
		
		MyDLLNode<E> current = head;
		int i = 0;
		
		while(current != null) {
			arr[i] = current.getElement();
			
			current = current.getNext();
			i++;
		}
		
		return arr;
    }	
	
	
	/**
	 * Encapsulates common 'getting node' logic as a private method
	 * @param index
	 * @return the node is of type MyDLLNode<E>
	 * 
	 * 
	 * update: decreases the time complexity from O(n) -> O(n/2)
	 */
	private MyDLLNode<E> getNode(int index){
//		MyDLLNode<E> current = head;
		
//		for(int i = 0; i < index; i++) {
//			current = current.getNext();
//		}
		
		MyDLLNode<E> current;
		if(index < (size / 2)) {
			current = head;
			for(int i = 0; i < index; i++) {
				current = current.getNext();
			}
		}else {
			current = tail;
			for(int i = size - 1; i > index; i--) {
				current = current.getPrev();
			}
		}
		
		return current;
	}
	
	/**
	 * Follows the implementation of java.util.LinkedList<E> unlink method
	 * @param target
	 * @return return the element in the target node
	 */
	private E unlink(MyDLLNode<E> target) {
		
		E ele = target.getElement();
		
		MyDLLNode<E> prevNode = target.getPrev();
		MyDLLNode<E> nextNode = target.getNext();
		
		if(prevNode == null) {
			head = nextNode;
		}else {
			prevNode.setNext(nextNode);
		}
		
		
		if(nextNode == null) {
			tail = prevNode;
		}else {
			nextNode.setPrev(prevNode);
		}
		
		// Set the isolation node (target) to null to avoid heap memory leak.
		target.setNext(null);
		target.setPrev(null);
		
		size--;
		return ele;
		
		

		
	}
	
}
