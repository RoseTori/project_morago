package com.spring.springboot.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.security.SecurityScheme.In;
import io.swagger.v3.oas.models.security.SecurityScheme.Type;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Value("${app.api.title}")
    private String title;

    @Value("${app.api.description}")
    private String description;

    @Value("${app.api.version}")
    private String version;

    @Value("${app.api.server-url}")
    private String serverUrl;

    private static final String WEBSOCKET_DOCS = """

        ## Real-Time Communication (WebSockets/STOMP)

        This section documents the required setup for real-time signaling and notifications. Clients must connect to the WebSocket endpoint and authenticate with the JWT token.

        ### 1. Connection Details
        * **Endpoint:** `/ws`
        * **Protocol:** STOMP over WebSocket.
        * **Authentication:** Requires JWT in handshake. 

        ### 2. Subscription Destinations

        | Purpose | Client Subscribe | Access | Payload |
        | :--- | :--- | :--- | :--- |
        | **Call Signaling** | `/user/queue/calls` | Caller/Recipient | `CallEventDTO` |
        | **Transactions** | `/user/queue/transactions` | Authenticated User | `WsNotificationDTO` |
        | **General Notifications** | `/user/queue/notifications` | Authenticated User | `WsNotificationDTO` |
        | **Admin Events** | `/topic/admin/notifications` | Admin Only | `WsNotificationDTO` |

        ### 3. Payload Structures

        #### CallEventDTO (Call Signaling)
        * **`callId` (Long):** Call identifier.
        * **`status` (String):** New call status (e.g., `RINGING`, `ACTIVE`, `ENDED`).
        * **`channelName` (String):** WebRTC channel token (sent when status is `ACTIVE`).
        * **`role` (String):** Context for receiver (`CALLER_CALL_UPDATE` or `RECIPIENT_CALL_UPDATE`).

        #### WsNotificationDTO (General Notifications)
        * **`type` (String):** Notification category (e.g., `DEPOSIT_CONFIRMED`).
        * **`title` (String):** Short message title.
        * **`message` (String):** Full notification message.
        * **`timestamp` (String):** Event time.
        """;

    @Bean
    public OpenAPI openAPI() {

        // Define security scheme for JWT Bearer Token
        SecurityScheme bearerScheme = new SecurityScheme()
                .type(Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .in(In.HEADER)
                .name("Authorization");

        return new OpenAPI()
                .info(new Info()
                        .title(title)
                        .description(description)
                        .version(version)
                )
                .addServersItem(new Server().url(serverUrl))

                // Add JWT security scheme
                .schemaRequirement("bearerAuth", bearerScheme)

                // Apply security globally (secured endpoints)
                .addSecurityItem(new SecurityRequirement()
                        .addList("bearerAuth"));
    }
}