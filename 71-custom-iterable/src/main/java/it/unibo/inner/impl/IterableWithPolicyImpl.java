package it.unibo.inner.impl;

import it.unibo.inner.api.IterableWithPolicy;
import it.unibo.inner.api.Predicate;

import java.util.Iterator;

public class IterableWithPolicyImpl<T> implements IterableWithPolicy<T> {

    private final T[] elements;
    private Predicate<T> filter;

    public IterableWithPolicyImpl(final T[] elements) {
        this(elements, new Predicate<T>() {
            @Override
            public boolean test(final T elem) {
                return true; // true perchè gli elementi deve tenerli tutti
            }
        });
    }

    public IterableWithPolicyImpl(final T[] elements, Predicate<T> filter) {
        this.elements = elements;
        this.filter = filter;
    }

    /* Lo scopo è quello di cambiare la regola di un oggetto già creato, riceve la nuova regola e la salva */
    @Override
    public void setIterationPolicy(Predicate<T> filter) {
        /* Metto la regola nel nuovo campo */
        this.filter = filter;
    }

    /* Quando viene chiamato iterator(), questo crea l'iteratore, ma non scorre ancora niente. Restituisce un oggetto
    di tipo ArrayIterator posizionato all'inizio (index=0). Lo scorrimento avviene dopo, quando qualcuno chiama hasNext()
    e next() su quell'iteratore, a mano o tramite un for-each */
    @Override
    public Iterator<T> iterator() {
            return new ArrayIterator();
    }

    /* Inner class: è legata all'oggetto esterno ovvero quello che contiene l'array (IterableWithPolicyImpl), quindi
    può leggere il suo array. Tiene la posizione corrente dello scorrimento */
    private class ArrayIterator implements Iterator<T> {
        /* La posizione di un array è un numero intero e lo metto uguale a 0 perchè si parte dal primo elemento
        che ha indice 0, non metto final perchè il valore deve cambiare ogni volta che chiamo next() */
        private int index = 0;

        /* Questo metodo risponde alla domanda se ci sono altri elementi da leggere, pertanto ritorna true se ci sono
        altri elementi da leggere, infatti se l'indice è minore del numero degli elementi del vettore (elements.length)
        allora ci sono altri elementi da leggere e quindi return true */
        @Override
        public boolean hasNext() {
            /* Se l'indice non è arrivato alla fine dell'array e se l'elemento corrente non rispetta la regola, viene 
            scartato e va avanti di uno, il ! davanti a filter ribalta il risultato  */
            while (index < elements.length && !filter.test(elements[index])) {
                index++;
            }
            return index < elements.length;
        }


        /* In questo metodo che fa parte di Iterator, salvo in una variabile l'elemento alla posizione index, 
        successivamente incremento l'indice e poi faccio il return della variabile, quindi in pratica lo scopo
        di next() è di passare al prossimo elemento, cioè restituisce l'elemento corrente e poi avanza di uno */
        @Override
        public T next() {
            hasNext();
            T element = elements[index];
            index++;
            return element;
        }

    }
}