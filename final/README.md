# Canton Onboarding - Final

This is the final Canton setup for the attestor integration.

## Prerequisite

Please check whether you have everything set up properly [here](../misc/README.md).

## Oauth provider

You need to setup a user on your OAuth provider so the attestor can use it to do actions on behalf of the Canton user.

Ledger API accepts a JWT token for each request. This JWT token should contain certain fields so the Canton Network can identify the corresponding user. These fields should be:

- `aud`: Sets the OIDC Audience field
- `sub`: Contains the username who the token belongs to
- `scope`: Sets the scope where the token operates on, it must contain: `daml-ledger-api`

These fields are encoded into the JWT token if the OAuth provider is set up properly.

### Keycloak

See [keycloak.md](keycloak.md) for detailed setup instructions.

### Auth0

See [auth0.md](auth0.md) for detailed setup instructions.

### Validate token

If you have any issue you can validate the JWT token with this script:

```bash
sh scripts/jwt_check {JWT_TOKEN}
```

This will output the field values for example:

```bash
JWT Token Fields:
==================
Audience (aud): [
  "https://wallet-ibtc-testnet.console.test.canton.ibtc.network/api",
  "account"
]
Subject (sub): bitsafe-attestor-user-1
Scope: daml_ledger_api ibtc-testnet_audience profile email
```

We can assist further if you can send this output to us.

## Grant rights

This step grants rights to your user to act as the decentralized party.

### Setup access token

You need to create a token as described in the [Create token section](../misc/README.md#create-token), but the CLIENT_ID and CLIENT_SECRET should belong to the user you created above.

### Set username

You should set the USER_NAME to the same value that you added in step 0.

```bash
export USER_NAME=bitsafe-attestor...
```
### Run script

```bash
canton run GrantRights.sc -c ../misc/connect.conf
```
