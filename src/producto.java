public class producto {
    private Integer cod;
    private String descr;
    private Double prUnit;

    public producto(Integer cod, String descr, Double prUnit) {
        this.cod = cod;
        this.descr = descr;
        this.prUnit = prUnit;
    }


    public Integer getCod() {return cod;}
    public String getDescr() {return descr;}
    public Double getPrUnit() {return prUnit;}

    public String toString() {return cod+"\t"+descr+"\t"+prUnit+"\n";}
}
