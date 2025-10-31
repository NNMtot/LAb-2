
                public class Producto {
                private String codigo;
                private String nombre;
                private double precio;
                private int stock;
                private static int contadorProductos=0;


                /**
                 * Constructor parametrizado de Producto.
                * @param codigo Código del producto.
                * @param nombre Nombre del producto.
                * @param precio Precio del producto.
                * @throws IllegalArgumentException si precio es negativo o nombre/código es nulo o vacío.
                */

                public Producto(String nombre, String codigo, double precio, int stock) {
                setNombre(nombre);
                setCodigo(codigo);
                setPrecio(precio);
                setStock(stock);
                contadorProductos++;
                }

                public static int getContadorProductos(){
                return contadorProductos;

                }

                public String getCodigo(){
                return codigo;

                }
                public String getNombre(){
                return nombre;

                } 

                public double getPrecio(){
                return precio;

                } 

                public int getStock(){
                return stock;

                }

                public void setCodigo(String codigo){
                if(codigo == null|| codigo.trim().isEmpty()){
                    throw new IllegalArgumentException("El codigo es requerido. ");
                }
                this.codigo = codigo;
                }

                public void setNombre(String nombre){
                if(nombre == null|| nombre.trim().isEmpty()){
                    throw new IllegalArgumentException("El nombre es requerido. ");
                }
                this.nombre = nombre;

                }


                public void setPrecio(double precio){
                if(precio < 0){ 
                throw new IllegalArgumentException("El precio requerido. ");
                }
                this.precio = precio;
            
            }
            
            public void setStock(int stock){
            if(stock < 0){
                throw new IllegalArgumentException("La cantidad debe ser positiva");
            }
            this.stock = stock;
            }
                protected String getDetalleBase(){
                    return "Codigo: " + codigo + ", Nombre: " + nombre + ", Precio: " + precio;
            }

            public void vender(int cantidad){
                if (cantidad > this.stock) {
                throw new StockInsuficienteException("Stock insuficiente para " + this.nombre + ". Disponibles: " + this.stock );
                }
            if(cantidad <=0){
                throw new IllegalArgumentException("Stock insuficiente para " + this.nombre + ". Disponibles: " + this.stock);
            }
             this.stock -= cantidad;
            }
         }
        