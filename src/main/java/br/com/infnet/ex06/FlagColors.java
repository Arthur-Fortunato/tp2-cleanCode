package br.com.infnet.ex06;

import java.util.List;

public class FlagColors {
    public List<Color> getFlagColors(Nationality nationality) {
        return nationality.getColors();
    }
}

/*
se eu quisesse colocar novas nacionalidades eu teria que aumentar ainda mais o tamanho do switch,
além de que, o código do enunciado fazia tudo, desde o switch até a criação da lista de cores, o que
não segue princípios de clean code, é difícil de dar qualquer tipo de manutenção, ele também é difícil de reutilizar,
por isso, troquei o switch por enum, se alguém futuramente quiser adicionar novas nacionalidades ou usar essas cores em outra função
é só adicionar, ou pegar do enum que foi criado, isso deixa o código reutilizável e mais limpo
*/
