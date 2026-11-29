package algorithm_study.common;

@FunctionalInterface 
public interface SolutionInterface<T, R> {
  R solve(T input);  
}
