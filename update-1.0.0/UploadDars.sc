def main(): Unit = {
  val governanceDarPath = "./dars/cbtc-governance-1.0.0.dar"
  val CBTCDarPath = "./dars/cbtc-1.0.0.dar"

  participant.dars.upload(CBTCDarPath)
  participant.dars.upload(governanceDarPath)
}

main()
