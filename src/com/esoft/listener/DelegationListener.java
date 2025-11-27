package com.esoft.listener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;
import org.springframework.web.context.support.WebApplicationContextUtils;

@Service
public class DelegationListener implements HttpSessionListener {
    public void sessionCreated(HttpSessionEvent se) {
        ApplicationContext context = 
            WebApplicationContextUtils.getWebApplicationContext(
                se.getSession().getServletContext()
            );

        HttpSessionListener target = 
            context.getBean("mySessionListener", HttpSessionListener.class);
        target.sessionCreated(se);
    }

	@Override
	public void sessionDestroyed(HttpSessionEvent se) {
		 ApplicationContext context = 
		            WebApplicationContextUtils.getWebApplicationContext(
		                se.getSession().getServletContext()
		            );

		        HttpSessionListener target = 
		            context.getBean("mySessionListener", HttpSessionListener.class);
		        target.sessionDestroyed(se);		
	}
}