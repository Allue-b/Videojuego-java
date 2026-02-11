package model;

public enum TipoMagia {
    blanco(1), negro(2);
    private int tipo;

    private TipoMagia(int n) {
        this.tipo = n;

    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }
    public TipoMagia entero(int tipo){
        for (TipoMagia t:TipoMagia.values()){
            if (t.tipo==tipo){
                return t;
            }
        }
        throw new IllegalArgumentException("Tipo de magia no válido: " + tipo);
    }
}
