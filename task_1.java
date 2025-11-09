@Test
public void checkIsAdultWhenAgeIsMoreThan18True() {
    Program program = new Program();
    boolean isAdult = program.checkIsAdult(19);
    assertEquals("True если поользователю более 18 лет", true, isAdult);// Напиши код здесь
}