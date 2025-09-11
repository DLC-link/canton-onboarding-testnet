# Canton Onboarding - Update 1.0.0

This update resolves a few issues what we encountered in our DARs

## Prerequisite

Please check whether you have everything set up properly [here](../misc/README.md).

## Run the Scala scripts

1. Move into the update-1.0.0 folder if you are not there yet

```bash
cd update-1.0.0
```

2. Run the Scala script to upload dars

```bash
canton run UploadDars.sc -c ../misc/connect.conf
```

4. Validate the success of upload

```bash
canton run ValidateDars.sc -c ../misc/connect.conf
```
