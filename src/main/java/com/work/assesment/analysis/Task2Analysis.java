package com.work.assesment.analysis;

public class Task2Analysis {

    /*
     * 1. What is the exact cause of ConcurrentModificationException in Java?
     *
     * ConcurrentModificationException occurs when a collection is structurally
     * modified while iterating over it using an Iterator or enhanced for-loop,
     * except through the Iterator's own remove() method.
     */

    /*
     * 2. What code pattern at line 142 most likely triggered this error?
     *
     * for (Transaction txn : transactions) {
     *     if (txn.isInvalid()) {
     *         transactions.remove(txn);
     *     }
     * }
     */

    /*
     * 3. Provide the minimal code change (one or two lines) that resolves this safely.
     *
     * Iterator<Transaction> iterator = transactions.iterator();
     * iterator.remove();
     */
}
