package it.unirc.pwm.circolo.util;

import java.util.Map;

import org.apache.struts2.ActionInvocation;
import org.apache.struts2.action.Action;
import org.apache.struts2.interceptor.Interceptor;

// il "portiere": controlla il login prima delle action riservate
public class AuthenticationInterceptor implements Interceptor {

	private static final long serialVersionUID = 1L;

	public void init() {
	}

	public void destroy() {
	}

	public String intercept(ActionInvocation invocation) throws Exception {
		Map<String, Object> sessione = invocation.getInvocationContext().getSession();

		// nessuno è entrato: l'action non parte, si va al login
		if (sessione.get("giocatore") == null && sessione.get("admin") == null)
			return Action.LOGIN;

		// qualcuno è entrato: lascio partire l'action
		return invocation.invoke();
	}
}