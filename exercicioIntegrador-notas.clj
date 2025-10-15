(ns exercicio-integrador.core
  (:gen-class))

(def pass-grade 60)

(defn grade->concept [g]
  (cond
    (>= g 90) "A"
    (>= g 80) "B"
    (>= g 70) "C"
    (>= g 60) "D"
    :else     "F"))

(defn final-message [avg]
  (if (>= avg 80)
    "Turma excelente!"
    (if (>= avg pass-grade)
      "Bom desempenho!"
      "É necessário melhorar!")))

(defn -main [& _]
  (println "Quantos alunos na turma?")
  (let [n (Integer/parseInt (read-line))]
    
    (loop [i 1
           total 0.0
           aprovados 0]
      (if (> i n)
        (let [media (/ total n)]
          (println)
          (println (format "Média da turma: %.1f" media))
          (println (str "Aprovados: " aprovados))
          (println (str "Desempenho geral: " (final-message media))))
        (do
          (println (str "Nome do aluno " i ":"))
          (let [nome (read-line)]
            (println "Nota:")
            (let [nota (Double/parseDouble (read-line))
                  conceito (grade->concept nota)
                  aprovados' (if (>= nota pass-grade) (inc aprovados) aprovados)]
              (println (str nome " - Conceito: " conceito))
              (recur (inc i) (+ total nota) aprovados'))))))))
