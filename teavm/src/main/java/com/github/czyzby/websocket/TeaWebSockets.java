package com.github.czyzby.websocket;

import com.github.czyzby.websocket.impl.TeaWebSocket;

import java.util.List;

/** Allows to initiate TeaVM web sockets module.
 *
 * @author SimonIT */
public class TeaWebSockets {

	private TeaWebSockets() {
	}

	/** Initiates {@link WebSockets.WebSocketFactory}. */
	public static void initiate() {
		WebSockets.FACTORY = new TeaWebSocketFactory();
	}

	/** Provides {@link TeaWebSocket} instances.
	 *
	 * @author SimonIT */
	protected static class TeaWebSocketFactory implements WebSockets.WebSocketFactory {
		@Override
		public WebSocket newWebSocket(final String url, List<String> protocols) {
			return new TeaWebSocket(url, protocols);
		}
	}
}
