package tribefire.extension.auth.test.model;

import com.braintribe.model.generic.reflection.EntityType;
import com.braintribe.model.generic.reflection.EntityTypes;

public interface ProcessOptionalPublic extends OptionalTestRequest {
	EntityType<ProcessOptionalPublic> T = EntityTypes.T(ProcessOptionalPublic.class);
}
