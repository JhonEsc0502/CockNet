package model;

class Almacen {
    private Producto[] productos;

    public Almacen() {
        productos = new Producto[10];
        for (int i = 0; i < 10; i++) {
            productos[i] = new Producto(i, "Producto" + i, 100);
        }
    }

    public synchronized String consultarStock(int id) {
        if (id >= 0 && id < productos.length) {
            Producto p = productos[id];
            return p.nombre + ": " + p.cantidad;
        }
        return "Producto no existe";
    }

    public synchronized String actualizarStock(int id, int cambio) {
        if (id >= 0 && id < productos.length) {
            Producto p = productos[id];
            if (p.cantidad + cambio < 0) {
                return "Stock insuficiente";
            }
            p.cantidad += cambio;
            return "Stock actualizado: " + p.cantidad;
        }
        return "Producto no existe";
    }
}