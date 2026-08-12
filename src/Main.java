void main() {
    Filme filme = new Filme();

    filme.setTitulo("suawadada");
    IO.println(filme.getTitulo());

    filme.setDuracao(-1);
    IO.println(filme.getDuracao());

    filme.setEstreia(LocalDate.of(2026,8,12));
    IO.println(filme.getEstreia());
}