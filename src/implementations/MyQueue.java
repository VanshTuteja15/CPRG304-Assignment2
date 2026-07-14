package implementations;

import exceptions.EmptyQueueException;
import utilities.Iterator;
import utilities.QueueADT;

/**
 * @author Parneet Kaur
 * @param <E>

 */
public class MyQueue<E> implements QueueADT<E> {
	private MyDLL<E> queue;
	
	
	public MyQueue() {
		queue = new MyDLL<>();
	}

	@Override
	public int size() {
		return queue.size();
	}

	@Override
	public void enqueue(E e) throws NullPointerException {
		queue.add(e);
	}

	@Override
	public boolean contains(E e) throws NullPointerException {
		return queue.contains(e);
	}

	@Override
	public boolean equals(QueueADT<E> that){
		if(that == this) return true; //compare with self
		
		if(that == null) return false; //defensive programming
		
		if(that.size() != size()) return false; // compare the size of 2 stacks
		
		Iterator<E> thisIt = iterator();
		Iterator<E> thatIt = that.iterator();
		
		while(thisIt.hasNext() && thatIt.hasNext()) {
			E thisEle = thisIt.next();
			E thatEle = thatIt.next();
			
			if(!thatEle.equals(thisEle)) {
				return false;
			}
		}
		
		return true;
	}

	@Override
	public void dequeueAll() {
		queue.clear();
	}

	@Override
	public boolean isEmpty() {
		return queue.isEmpty();
	}

	@Override
	public Iterator<E> iterator() {
		return queue.iterator();
	}

	@Override
	public E peek() throws EmptyQueueException {
		if(0 == queue.size()) throw new EmptyQueueException();
		return queue.get(0);
	}

	@Override
	public E dequeue() throws EmptyQueueException {
		if(0 == queue.size()) throw new EmptyQueueException();
		return queue.remove(0);
	}

	@Override
	public int search(E e) {
		Iterator<E> it = this.iterator();
		
		int i = 1; //1-based
		while(it.hasNext()) {
			if(e.equals(it.next())) {
				return i;
			}
			i++;
		}
		return -1;
	}

	@Override
	public Object[] toArray() {
		return queue.toArray();
	}

	@Override
	public E[] toArray(E[] arr) throws NullPointerException {
		return queue.toArray(arr);
	}

	@Override
	public boolean isFull() {
		return false;
	}

	

}
