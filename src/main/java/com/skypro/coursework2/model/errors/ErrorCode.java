package com.skypro.coursework2.model.errors;

public final class ErrorCode {
    //Список констант кодов ошибок
    //Запрашиваемое количество вопросов больше чем общее количество вопросов
    public static final int INOQIT = 1;
    //Некорректный вызов getRandomQuestion т.к. QuestionServise пуст
    public static final int ICGRQBCQSE = 2;
    //Метод не доступен - на переработке
    public static final int MNA = 3;
}
