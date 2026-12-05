:- use_module(library(clpfd)).

range(D, Stop, Step, I) :-
  I #= D + K*Step,
  I in 0..Stop,
  label([K]).

arg0(I, Arr, X) :-
  I1 is I + 1,
  arg(I1, Arr, X).

eq(X, Y) :- (Y == '?' -> true ; Y = X).

slice(D, Arr, P, Slice) :-
  functor(Arr, _, N),
  N1 is N - 1,

  findall(
    X,
    (
      range(D, N1, P, I),
      arg0(I, Arr, X)
    ),
    Slice
  ).

init(Instructions, Result) :-
  string_chars(Instructions, Chars),

  Arr =.. [arr|Chars],

  length(Chars, N),

  N1 is N - 1,

  between(1, N1, P),

  slice(0, Arr, P, Slice),

  (
    maplist(eq(_), Slice)
    -> Result = true
    ;  Result = false
  ).
