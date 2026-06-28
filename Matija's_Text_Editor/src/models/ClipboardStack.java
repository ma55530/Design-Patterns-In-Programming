package models;

import observers.ClipboardObserver;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class ClipboardStack {

    private Stack<String> texts = new Stack<>();
    private List<ClipboardObserver> observers = new ArrayList<>();

    public ClipboardStack(){ }

    public void push(String text){
        texts.push(text);
        notifyObservers();
    }

    public String pop(){
        if(texts.isEmpty()) return null;
        String top = texts.pop();
        notifyObservers();
        return top;
    }

    public String peek(){
        if(texts.isEmpty()) return null;
        return texts.peek();
    }

    public boolean isEmpty(){
        return texts.isEmpty();
    }

    public void clear(){
        if (texts.isEmpty()) return;
        texts.clear();
        notifyObservers();
    }

    public void addClipboardObserver(ClipboardObserver o)    { observers.add(o); }
    public void removeClipboardObserver(ClipboardObserver o) { observers.remove(o); }

    public void notifyObservers(){
        for(ClipboardObserver o : observers){
            o.updateClipboard();
        }
    }
}
