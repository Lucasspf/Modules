import br.com.myapp.security.SecuritManager;
import br.com.myapp.security.impl.SecuritManagerImpl;

module securityimpl {
    requires security;
   requires java.desktop;
    provides SecuritManager with SecuritManagerImpl;
}