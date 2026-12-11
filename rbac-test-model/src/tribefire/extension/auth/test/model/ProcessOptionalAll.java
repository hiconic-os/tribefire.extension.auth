package tribefire.extension.auth.test.model;

import com.braintribe.model.generic.reflection.EntityType;
import com.braintribe.model.generic.reflection.EntityTypes;

import tribefire.extension.auth.rbac.annotation.AllowRoles;

@AllowRoles("$all")
public interface ProcessOptionalAll extends OptionalTestRequest {
	EntityType<ProcessOptionalAll> T = EntityTypes.T(ProcessOptionalAll.class);
}
