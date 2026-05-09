package sistema;


@InterceptorBinding
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Auditoria {

    void registrar(Usuario nombre, Evento evento);
}

