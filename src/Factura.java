public class Factura {
    public static void main(String[] args) throws Exception {
        System.out.println("Rojo Color Paella Inc,");
        System.out.println("Carretera Muelle 38");
        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.printf("%-30s%-30s%-30s%30s%n", "FACTURAR A", "ENVIAR A", "Nº DE FACTURA", "ES-001");
        System.out.printf("%-30s%-30s%-30s%30s%n", "FACTURAR A", "ENVIAR A", "FECHA", "29.01.2019");
        System.out.printf("%-30s%-30s%-30s%30s%n", "FACTURAR A", "ENVIAR A", "Nº DE PEDIDO", "1730/2019");
        System.out.printf("%-30s%-30s%-30s%30s%n", "FACTURAR A", "ENVIAR A", "FECHA VCTO", "29.01.2019");
        System.out.println("");
        System.out.println("");
        System.out.println("──────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        System.out.printf("%-30s%90s%n", "Total Factura", "199,65 EUR");
        System.out.println("──────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        System.out.println("");
        System.out.println("");
        System.out.printf("%-10s%-50s%-30s%30s%n", "CANT.", "DESCRIPCIÓN", "PRECIO UNITARIO", "IMPORTE");
        System.out.printf("%-10s%-50s%-30s%30s%n", "1", "Talla Pequeña de luces en rojo", "100,00", "100,00");
        System.out.printf("%-10s%-50s%-30s%30s%n", "2", "Muy grande churrolito", "25,00", "50,00");
        System.out.printf("%-10s%-50s%-30s%30s%n", "3", "Equipaje de fútbol", "5,00", "15,00");
        System.out.println("");
        System.out.printf("%-10s%-50s%-30s%30s%n", "", "", "Subtotal", "165,00");
        System.out.printf("%-10s%-50s%-30s%30s%n", "", "", "IVA 21,0%", "34,65");

    }   
}
