# Lab 02 - Answers

## In the lab

**Part 1.** Which line fails, and is it at compile time or at run time?

- My prediction: I expected the incorrect cast to cause an error.
- What happened: The program failed at run time with a ClassCastException because an Integer was cast to a String. After using generics, the compiler catches this error at compile time.

**Part 3.** What does the compiler say when `max` has no bound, and why?
The compiler cannot compare generic type T because it has no defined ordering.
We use T extends Comparable<? super T> to ensure that T can be compared using compareTo().
This allows max() to work with Integers, Strings, and Students.

**Part 4.** Why does Java refuse to pass a `List<Integer>` to `sum(List<Number>)`?
- My prediction: I expected Java to reject the call because List<Integer> is not a subtype of List<Number>.
- After the experiment: Java uses invariant generics. If it allowed this, we could add a Double to a List<Integer>, causing a type safety problem. Using List<? extends Number> allows reading different Number types safely.

## At home

**Q1.** Compiler message for the wrongly ordered pipeline, and what it means: The compiler reports that trim() cannot be found for type Integer. This happens because the previous step returns an Integer, but the next step expects a String. The compiler prevents incompatible steps from being connected.

**Q2.** Why does `then` need its own type parameter `S`? Why is `R` not enough? 
The type parameter R represents the current output type. The new type parameter S represents the output type of the next step. This allows the pipeline to change its output type while keeping the original input type.

**Q3.** What would go wrong if `then` changed the current pipeline and returned `this`? 
The original pipeline would change whenever we add a new step. This would break branching because two pipelines created from the same base could affect each other. Returning a new pipeline keeps the original unchanged.

**Q4.** The `List<Transformer<?, ?>>` design: where is a cast needed, and what is lost?
A cast is needed when passing the output of one transformer to the next transformer because the wildcard types hide the connection between them. This loses compile-time type safety because the compiler cannot check whether the output type of one step matches the input type of the next step.
