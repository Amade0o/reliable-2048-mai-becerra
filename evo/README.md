Corrimos EvoSuite sobre una copia del código a la que le sacamos todo lo que usa Math.random(), para que no haya tests flaky.

Comando (con Java 8, desde evo/):

java -jar ../evosuite-1.0.6.jar -class ar.edu.unrc.game2048.Board -projectCP classes -Dsearch_budget=300 -Dminimization_timeout=600 -Dassertion_timeout=600 -Dno_runtime_dependency=true -Dmock_if_no_generator=false

Para Cell es igual, cambiando -class.

Resultados:
Board: 54 tests, 95% de líneas, 79% de ramas, 53% de mutation score.
Cell: 27 tests, 96% de líneas, 89% de ramas, 75% de mutation score.

La primera vez salieron tests gigantes e ilegibles porque a EvoSuite no le alcanzó el tiempo para minimizarlos (decía "Minimization timeout" en el log). Se arregla con -Dminimization_timeout=600 y -Dassertion_timeout=600.
