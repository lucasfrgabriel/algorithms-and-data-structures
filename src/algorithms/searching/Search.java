package algorithms.searching;

import base_interfaces.Measurable;

public interface Search<T> extends Measurable {

    T search(T target);

}