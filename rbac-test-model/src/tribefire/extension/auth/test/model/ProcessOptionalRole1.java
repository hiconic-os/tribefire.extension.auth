package tribefire.extension.auth.test.model;

import com.braintribe.model.generic.reflection.EntityType;
import com.braintribe.model.generic.reflection.EntityTypes;

import tribefire.extension.auth.rbac.annotation.AllowRoles;

@AllowRoles("role1")
public interface ProcessOptionalRole1 extends OptionalTestRequest {
	EntityType<ProcessOptionalRole1> T = EntityTypes.T(ProcessOptionalRole1.class);
}
