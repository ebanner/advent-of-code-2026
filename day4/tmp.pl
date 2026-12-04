main(Pattern, Results) :-
  length(Results, 3),

  maplist([X]>>member(X, ['r', 'o', 'y']), Results).
