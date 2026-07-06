// Sabrina Hussein Ahmad (C1240037)

import java.util.Scanner;

public class EvcPlus {
    static double walletBalance = 500;
    static Scanner sc = new Scanner(System.in);
    static int securePin = 1234;

    public static void main(String[] args) {

        System.out.println("GELI Codka *770#");
        String dialCode = sc.nextLine();

        if (!dialCode.equals("*770#")) {
            System.out.println("invalid");
            return;
        } else {
            System.out.println("sucesful");
        }

        int attempts = 3;

        while (attempts > 0) {
            System.out.print("Enter your PIN: ");
            int enteredPin = sc.nextInt();

            if (enteredPin == securePin) {
                System.out.println("Gudaha ayaad u gashay");
                break;
            } else {
                attempts--;
                if (attempts > 0) {
                    System.out.println("PIN-ka waa qalad");
                    System.out.println("Fursadaha haray: " + attempts);
                } else {
                    System.out.println("3 jeer ayaad qaladday.");
                    System.out.println("Account-ka waa la xannibay.");
                    System.exit(0);
                }
            }
        }

        String[] menuItems = {
                "1. itus haraaga",
                "2. kaarka hadalka",
                "3. bixi biil",
                "4. u wareeji EVC Plus",
                "5. warbixin kooban",
                "6. salaam bank",
                "7. mareynta",
                "8. bill payment",
                "9. EXIT"
        };
        System.out.println("EVC PLUS");
        for (String item : menuItems) {
            System.out.println(item);
        }

        System.out.println("Dooro");
        int selectedOption = sc.nextInt();

        switch (selectedOption) {
            case 1:
                checkBalance();
                break;
            case 2:
                rechargeServicesMenu();
                break;
            case 3:
                settleBill();
                break;
            case 4:
                sendToEvcPlus();
                break;
            case 5:
                accountSummary();
                break;
            case 6:
                salaamBankServices();
                break;
            case 7:
                accountSettings();
                break;
            case 8:
                payBillService();
                break;
            case 9:
                System.out.println("Mahadsanid");
                System.exit(0);
                break;
            default:
                System.out.println("Doorashadada Wee khaldanthy");
        }
    }

    public static void checkBalance() {
        System.out.println("fadlan geli pin");
        int enteredPin = sc.nextInt();
        if (enteredPin == securePin) {
            System.out.println("succesful");
            System.out.println("Haraagagu waa $" + walletBalance);
        } else {
            System.out.println("pink wa qalad");
        }
    }

    public static void rechargeServicesMenu() {
        String[] rechargeMenu = {
                "1. ku shubo airtime",
                "2. ugu shub airtime",
                "3. MIFI packages",
                "4. ku shubo internet",
                "5. ugu shub qof kale",
                "6. EXIT"
        };
        System.out.println("airtimeMenu");
        for (String item : rechargeMenu) {
            System.out.println(item);
        }

        System.out.print("Doorashadaada: ");
        int subOption = sc.nextInt();

        if (subOption == 1) {
            System.out.print("Fadlan geli lacagta: ");
            double amount = sc.nextDouble();
            if (amount <= 0) {
                System.out.println("amount must be greater than 0");
                return;
            }
            if (amount <= walletBalance) {
                walletBalance -= amount;
                System.out.println("Ku shubashadu waa successful. Haraagaaga cusub: $" + walletBalance);
            } else {
                System.out.println("Haraagagu kuguma filna!");
            }

        } else if (subOption == 2) {
            System.out.println("fadlan geli mobilka");
            String mobileNumber = sc.next();
            System.out.println("fadlan geli lacagta");
            double moneyAmount = sc.nextDouble();
            System.out.println("fadlan geli pin");
            int enteredPin = sc.nextInt();
            if (enteredPin != securePin) {
                System.out.println("pink wa qalad");
                return;
            }
            System.out.println("ma hubta ina ugu shubtid " + mobileNumber);
            System.out.println("1. haa");
            System.out.println("2. maya");
            int confirmChoice = sc.nextInt();
            if (confirmChoice == 1) {
                if (!mobileNumber.startsWith("61") || mobileNumber.length() != 9) {
                    System.out.println("invalid number length");
                    return;
                }
                if (moneyAmount <= 0) {
                    System.out.println("amount must be greater than 0");
                    return;
                }
                walletBalance -= moneyAmount;
                System.out.println("ku shubashada wa la aqbalay. Haraagaaga cusub: $" + walletBalance);
            } else if (confirmChoice == 2) {
                System.out.println("howlgalka laguma guleysan");
            } else {
                System.out.println("mahadsanid");
            }

        } else if (subOption == 3) {
            System.out.println("internet bundle recharge");
            double cost = 0;
            int gb = 0;
            boolean validCategory = false;
            int category = 0;
            while (!validCategory) {
                System.out.println("1. isbuucle");
                System.out.println("2. maalinle");
                System.out.println("3. bille");
                System.out.println("4. EXIT");
                System.out.print("Doorashadaada: ");
                category = sc.nextInt();
                if (category >= 1 && category <= 4) {
                    validCategory = true;
                } else {
                    System.out.println("fadlan dooro mar kale");
                }
            }

            if (category == 4) {
                return;
            }

            boolean validBundle = false;
            while (!validBundle) {
                if (category == 1) {
                    System.out.println("1. $5 = 10GB");
                    System.out.println("2. $10 = 25GB");
                } else if (category == 2) {
                    System.out.println("1. $1 = 2GB");
                    System.out.println("2. $2 = 5GB");
                } else {
                    System.out.println("1. $20 = 40GB");
                    System.out.println("2. $40 = 85GB");
                    System.out.println("3. $60 = 150GB");
                    System.out.println("4. $25 = monthly unlimited");
                }
                int bundleChoice = sc.nextInt();

                if (category == 1) {
                    if (bundleChoice == 1) { cost = 5; gb = 10; validBundle = true; }
                    else if (bundleChoice == 2) { cost = 10; gb = 25; validBundle = true; }
                    else { System.out.println("fadlan dooro mar kale"); }
                } else if (category == 2) {
                    if (bundleChoice == 1) { cost = 1; gb = 2; validBundle = true; }
                    else if (bundleChoice == 2) { cost = 2; gb = 5; validBundle = true; }
                    else { System.out.println("fadlan dooro mar kale"); }
                } else {
                    if (bundleChoice == 1) { cost = 20; gb = 40; validBundle = true; }
                    else if (bundleChoice == 2) { cost = 40; gb = 85; validBundle = true; }
                    else if (bundleChoice == 3) { cost = 60; gb = 150; validBundle = true; }
                    else if (bundleChoice == 4) { cost = 25; gb = 0; validBundle = true; }
                    else { System.out.println("fadlan dooro mar kale"); }
                }
            }

            if (walletBalance < cost) {
                System.out.println("Haraagagu kuguma filna!");
                return;
            }
            System.out.println("fadlan geli MIFI user");
            String mifiUser = sc.next();
            if (mifiUser.startsWith("61") && mifiUser.length() == 9) {
                System.out.println("MIFI userka wa qalad");
                return;
            }
            System.out.println("1. haa");
            System.out.println("2. maya");
            int confirmBundle = sc.nextInt();
            if (confirmBundle == 1) {
                walletBalance -= cost;
                if (gb == 0) {
                    System.out.println("monthly unlimited bundle si guul ah ayaa loo iibsaday. Haraagaaga cusub: $" + walletBalance);
                } else {
                    System.out.println(gb + "GB bundle si guul ah ayaa loo iibsaday. Haraagaaga cusub: $" + walletBalance);
                }
            } else {
                System.out.println("howlgalka laguma guleysan");
            }

        } else if (subOption == 4) {
            System.out.println("fadlan geli lacagta");
            int moneyAmount = sc.nextInt();
            if (moneyAmount <= 0) {
                System.out.println("amount must be greater than 0");
                return;
            }
            if (moneyAmount <= walletBalance) {
                walletBalance -= moneyAmount;
                System.out.println("waxa ku shubatay " + moneyAmount + " haragaga cusub waa: $" + walletBalance);
            } else {
                System.out.println("haragagu kuguma filno");
            }

        } else if (subOption == 5) {
            System.out.println("fadlan geli mobilka qofka lacagta loo diri doono");
            String mobileNumber = sc.next();
            System.out.println("fadlan geli lacagta aad ugu shubi doonto");
            double moneyAmount = sc.nextDouble();
            System.out.println("fadlan geli pin");
            int enteredPin = sc.nextInt();
            if (enteredPin != securePin) {
                System.out.println("pink wa qalad");
                return;
            }
            System.out.println("ma hubta inaad $" + moneyAmount + " ugu shubeyso " + mobileNumber);
            System.out.println("1. haa");
            System.out.println("2. maya");
            int confirmChoice = sc.nextInt();
            if (confirmChoice == 1) {
                if (!mobileNumber.startsWith("61") || mobileNumber.length() != 9) {
                    System.out.println("invalid number length");
                    return;
                }
                if (moneyAmount <= 0) {
                    System.out.println("amount must be greater than 0");
                    return;
                }
                walletBalance -= moneyAmount;
                System.out.println("$" + moneyAmount + " si guul ah ayaa ugu shubay " + mobileNumber + ". Haraagaaga cusub: $" + walletBalance);
            } else if (confirmChoice == 2) {
                System.out.println("howlgalka laguma guleysan");
            } else {
                System.out.println("mahadsanid");
            }
        }
    }

    public static void settleBill() {
        System.out.println("bixi biil");
        System.out.println("1. post paid");
        System.out.println("2. ku iibso");
        System.out.println("3. EXIT");
        System.out.println("doorosho");
        int option = sc.nextInt();

        if (option == 1) {
            System.out.println("1. ogow biilka");
            System.out.println("2. bixi biil");
            System.out.println("3. ka bixi biil");
            int subChoice = sc.nextInt();

            if (subChoice == 1) {
                System.out.println("error occured , please try again");

            } else if (subChoice == 2) {
                System.out.println("fadlan geli lacagta");
                int amount = sc.nextInt();
                System.out.println("ma hubtaa inaa bixisid biil lacagtiisu tahay $" + amount);
                System.out.println("1. haa");
                System.out.println("2. maya");
                int confirmChoice = sc.nextInt();
                if (confirmChoice == 1) {
                    if (amount <= 0) {
                        System.out.println("amount must be greater than 0");
                        return;
                    }
                    if (amount > walletBalance) {
                        System.out.println("haragaga kuguma filno");
                        return;
                    }
                    walletBalance -= amount;
                    System.out.println("waxa bixisay billka $" + amount + " haraagaga cusub waa: $" + walletBalance);
                } else if (confirmChoice == 2) {
                    System.out.println("waa mahadsanthy");
                } else {
                    System.out.println("choice qaldan");
                }

            } else if (subChoice == 3) {
                System.out.println("fadlan geli mobile");
                String mobileNumber = sc.next();
                System.out.println("fadlan geli lacagta");
                int amounts = sc.nextInt();
                System.out.println("ma hubta inaa ka bixisid biil lacagtiisu tahay $" + amounts + " oo laga rabo " + mobileNumber);
                System.out.println("1. haa");
                System.out.println("2. maya");
                int confirmChoice = sc.nextInt();
                if (confirmChoice == 1) {
                    if (!mobileNumber.startsWith("61") || mobileNumber.length() != 9) {
                        System.out.println("invalid number length");
                        return;
                    }
                    if (amounts <= 0) {
                        System.out.println("amount must be greater than 0");
                        return;
                    }
                    if (amounts > walletBalance) {
                        System.out.println("haragagu kuguma filno");
                        return;
                    }
                    walletBalance -= amounts;
                    System.out.println("waxa bixisay $" + amounts + " haraagaga cusub waa: $" + walletBalance);
                } else if (confirmChoice == 2) {
                    System.out.println("waa mahadsantahy");
                } else {
                    System.out.println("choice qaldan");
                }
            }
        }
        if (option == 2) {
            System.out.println("geli aqqonsiga");
            int identityNumber = sc.nextInt();
            if (identityNumber < 0) {
                System.out.println("aqoonsi wuu qaldanyahay");
            } else {
                System.out.println("waa lagu aqonsaday");
            }
        }
    }

    public static void sendToEvcPlus() {
        System.out.println("Fadlan geli mobileka");
        String mobileNumber = sc.next();
        System.out.println("fadlan geli lacagta");
        int amount = sc.nextInt();
        System.out.println("ma hubta inaad $" + amount + " u warejineysid " + mobileNumber);
        System.out.println("1. haa");
        System.out.println("2. maya");
        System.out.println("3. EXIT");
        int confirmChoice = sc.nextInt();
        if (confirmChoice == 1) {
            if (!mobileNumber.startsWith("61") || mobileNumber.length() != 9) {
                System.out.println("invalid number length");
                return;
            }
            if (amount <= 0) {
                System.out.println("amount must be greater than 0");
                return;
            }
            if (amount > walletBalance) {
                System.out.println("haraagagu kuguma filno");
                return;
            }
            walletBalance -= amount;
            System.out.println("$" + amount + " waxaa uwarejisa " + mobileNumber + ". Haraagaaga cusub: $" + walletBalance);
        } else if (confirmChoice == 2) {
            System.out.println("howlgalka laguma guleysan");
        } else {
            System.out.println("mahadsanid");
        }
    }

    public static void accountSummary() {
        System.out.println("warbixin kooban");
        System.out.println("1. last action");
        System.out.println("2. wareejinta udanbesay");
        System.out.println("3. iibsashadi udanbeysay");
        System.out.println("4. last 3 actions");
        System.out.println("5. email me my activity");
        System.out.println("6. EXIT");
        System.out.println("dorosho");
        int option = sc.nextInt();

        if (option == 1) {
            System.out.println("$5 ayaad u warejisay 25261******, tariikda 25/06/26");

        } else if (option == 2) {
            System.out.println("1. u dirat");
            System.out.println("2. ka heshay");
            int subOption = sc.nextInt();
            if (subOption == 1) {
                System.out.println("fadlan geli mobileka");
                String mobileNumber = sc.next();
                if (!mobileNumber.startsWith("61") || mobileNumber.length() != 9) {
                    System.out.println("invalid number length");
                    return;
                }
                System.out.println("waxa ka udirtay 10$ " + mobileNumber);
            } else {
                System.out.println("waxa ka heshay 10$");
            }

        } else if (option == 3) {
            System.out.println("fadlan gali aqoonsigada");
            int identityNumber = sc.nextInt();
            System.out.println("walugu guleystay aqoonsiga: " + identityNumber);

        } else if (option == 4) {
            System.out.println("your mini statement has been sent as sms to your registered mobile no");

        } else if (option == 5) {
            System.out.println("fadlan gali emailkaaga");
            String emailAddress = sc.next();
            if (!emailAddress.contains("@gmail") || !emailAddress.contains(".com")) {
                System.out.println("gmail wu qaldanyahy");
                return;
            }
            System.out.println("fadlan geli tarikhdi hore : malin|bisha|sanad");
            int fromDay = sc.nextInt();
            int fromMonth = sc.nextInt();
            int fromYear = sc.nextInt();
            if (fromYear < 2000 || fromYear > 2026) { System.out.println("sanadka waa qalad"); return; }
            if (fromMonth < 1 || fromMonth > 12) { System.out.println("bishaa waa qalad"); return; }
            if (fromDay < 1 || fromDay > 31) { System.out.println("malinta waa qalad"); return; }
            System.out.println(fromDay + "/" + fromMonth + "/" + fromYear);

            System.out.println("fadlan geli tarikhdi dambe : malin|bisha|sanad");
            int toDay = sc.nextInt();
            int toMonth = sc.nextInt();
            int toYear = sc.nextInt();
            if (toYear < 2000 || toYear > 2026) { System.out.println("sanadka waa qalad"); return; }
            if (toMonth < 1 || toMonth > 12) { System.out.println("bishaa waa qalad"); return; }
            if (toDay < 1 || toDay > 31) { System.out.println("malinta waa qalad"); return; }
            System.out.println(toDay + "/" + toMonth + "/" + toYear);
            System.out.println("your request is being processed and activity will be emailed to " + emailAddress);
        }
    }

    public static void salaamBankServices() {
        while (true) {
            System.out.println("SALAAM BANK ");
            System.out.println("1. Itus haraagaga");
            System.out.println("2. Lacag dhigasho");
            System.out.println("3. Lacag qaadasho");
            System.out.println("4. Ka wareeji EVC Plus");
            System.out.println("5. U wareeji Account");
            System.out.println("6. Hubi wareejinta");
            System.out.println("7. Maareynta bankiga");
            System.out.println("8. Kala bax");
            System.out.println("9. Exit");
            System.out.print("Dooro: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Geli PIN-kaaga: ");
                    int balancePin = sc.nextInt();
                    if (balancePin == securePin) {
                        System.out.println("Haraagaaga waa: $" + walletBalance);
                    } else {
                        System.out.println("PIN-ka waa qaldan yahay.");
                    }
                    break;

                case 2:
                    System.out.print("Geli PIN-kaaga: ");
                    int depositPin = sc.nextInt();
                    if (depositPin == securePin) {
                        System.out.print("Geli lacagta: ");
                        double depositAmount = sc.nextDouble();
                        if (depositAmount <= 0) {
                            System.out.println("Qiimaha waa iney ka weynata 0.");
                        } else {
                            walletBalance += depositAmount;
                            System.out.println("Waad dhigtay lacag. Haraagaaga hadda waa: $" + walletBalance);
                        }
                    } else {
                        System.out.println("PIN-ka waa qaldan yahay.");
                    }
                    break;

                case 3:
                    System.out.print("Geli PIN-kaaga: ");
                    int withdrawPin = sc.nextInt();
                    if (withdrawPin == securePin) {
                        System.out.print("Geli lacagta: ");
                        double withdrawAmount = sc.nextDouble();
                        if (withdrawAmount <= 0) {
                            System.out.println("Qiimaha waa inu ka weynada 0");
                        } else if (withdrawAmount > walletBalance) {
                            System.out.println("Haraaga kuma filna.");
                        } else {
                            walletBalance -= withdrawAmount;
                            System.out.println("Waad qaaday lacagta. Haraagaaga hadda waa: $" + walletBalance);
                        }
                    } else {
                        System.out.println("PIN-ka waa qaldan yahay.");
                    }
                    break;

                case 4:
                    System.out.print("Soo geli numberka (9 digits): ");
                    String evcRecipient = sc.next();
                    if (!evcRecipient.matches("[679]\\d{8}")) {
                        System.out.println("Numberka waa qaldan yahay.");
                        break;
                    }
                    System.out.print("Geli lacagta: ");
                    double evcAmount = sc.nextDouble();
                    if (evcAmount <= 0) {
                        System.out.println("Qiimaha wuu inu ka weynada 0");
                        break;
                    }
                    if (evcAmount > walletBalance) {
                        System.out.println("Haraaga kuma filna.");
                        break;
                    }
                    System.out.print("Geli PIN-kaaga: ");
                    int evcTransferPin = sc.nextInt();
                    if (evcTransferPin == securePin) {
                        walletBalance -= evcAmount;
                        System.out.println("Lacagta waa la wareejiyay EVC: " + evcRecipient);
                        System.out.println("Haraagaaga hadda waa: $" + walletBalance);
                    } else {
                        System.out.println("PIN-ka waa qaldan yahay.");
                    }
                    break;

                case 5:
                    System.out.print("Soo geli account-ka (10-16 digits): ");
                    String accountNumber = sc.next();
                    if (!accountNumber.matches("\\d{10,16}")) {
                        System.out.println("Account number waa qaldan yahay.");
                        break;
                    }
                    System.out.print("Geli lacagta: ");
                    double accountAmount = sc.nextDouble();
                    if (accountAmount <= 0) {
                        System.out.println("Qiimaha wuu inu ka weynada 0.");
                        break;
                    }
                    if (accountAmount > walletBalance) {
                        System.out.println("Haraaga kuma filna.");
                        break;
                    }
                    System.out.print("Geli PIN-kaaga: ");
                    int accountTransferPin = sc.nextInt();
                    if (accountTransferPin == securePin) {
                        walletBalance -= accountAmount;
                        System.out.println("Lacagta waa la wareejiyay account: " + accountNumber);
                        System.out.println("Haraagaaga hadda waa: $" + walletBalance);
                    } else {
                        System.out.println("PIN-ka waa qaldan yahay.");
                    }
                    break;

                case 6:
                    System.out.print("Geli numberka (9 digits): ");
                    String verifyMobile = sc.next();
                    if (!verifyMobile.matches("[679]\\d{8}")) {
                        System.out.println("Numberka waa qaldan yahay.");
                        break;
                    }
                    System.out.print("Fadlan geli OTP: ");
                    int otpCode = sc.nextInt();
                    if (otpCode != 1234) {
                        System.out.println("OTP-gaaga waa qaldan yahay.");
                        break;
                    }
                    System.out.print("Geli PIN-kaaga: ");
                    int verifyPin = sc.nextInt();
                    if (verifyPin == securePin) {
                        System.out.println("Lacagta waxaa loo wareejiyay: " + verifyMobile);
                    } else {
                        System.out.println("PIN-ka waa qaldan yahay.");
                    }
                    break;

                case 7:
                    System.out.println("Maareynta Bankiga");
                    System.out.println("1. Beddel PIN-ka");
                    System.out.println("2. Beddel Password-ka E-Banking");
                    System.out.print("Dooro: ");
                    int settingsOption = sc.nextInt();
                    if (settingsOption == 1) {
                        System.out.print("Geli PIN-kaagii hore: ");
                        int previousPin = sc.nextInt();
                        if (previousPin == securePin) {
                            System.out.print("Geli PIN-ka cusub: ");
                            int newPinValue = sc.nextInt();
                            if (newPinValue < 0) {
                                System.out.println("pink kama yaran karo 0");
                                return;
                            } else if (newPinValue > 4) {
                                System.out.println("pink kama weynan karo 4 digit kama neh yaran karo");
                                return;
                            }

                            if (newPinValue == previousPin) {
                                System.out.println("PIN-ka cusub ma lamid noqon karo PIN-kii hore.");
                                break;
                            }
                            securePin = newPinValue;
                            System.out.println("PIN-ka waa la beddelay.");
                        } else {
                            System.out.println("PIN-kii hore waa qalad.");
                        }
                    } else if (settingsOption == 2) {
                        System.out.print("Geli PIN-kaaga si aad u xaqiijiso: ");
                        int confirmPin = sc.nextInt();
                        if (confirmPin == securePin) {
                            System.out.print("Geli password-ka cusub: ");
                            String newPassword = sc.next();
                            System.out.println("Password-ka waa la beddelay.");
                        } else {
                            System.out.println("PIN-ka waa qaldan yahay.");
                        }
                    }
                    break;

                case 8:
                    System.out.print("Fadlan geli aqoonsigaaga: ");
                    String exitId = sc.next();
                    if (!exitId.isEmpty()) {
                        System.out.println("Waad ka baxday Salaam Bank.");
                        return;
                    }
                    break;

                case 9:
                    System.out.println("Waad ka baxday Salaam Bank.");
                    return;

                default:
                    System.out.println("Dooro lambar sax ah (1-9).");
            }
        }
    }

    public static void accountSettings() {
        System.out.println("Maareynta");
        System.out.println("1. baddel lambarka sirta ah");
        System.out.println("2. badel luqada");
        System.out.println("3. wareeji mobile lumay");
        System.out.println("4. lacag xirasho");
        System.out.println("5. uceli lacag qaldantay");
        System.out.println("6. EXIT");
        System.out.println("doorosho");
        int option = sc.nextInt();

        if (option == 1) {
            System.out.println("soo gali pinka hore");
            int previousPin = sc.nextInt();
            if (previousPin != securePin) {
                System.out.println("pink wa qalad");
                return;
            }
            System.out.println("soo gali pinka cusub");
            int newPinValue = sc.nextInt();
            if (newPinValue <= 0) {
                System.out.println("pink ma shaqeyso");
                return;
            }
            if (newPinValue > 4) {
                System.out.println("4 digit kama badan karo pinka kama neh yaran karo");
                return;
            }
            if (newPinValue == securePin) {
                System.out.println("pink cusub ma la mid noqon karo pink hore");
                return;
            }
            securePin = newPinValue;
            System.out.println("pink si guul ah ayaa loo badalay");

        } else if (option == 2) {
            System.out.println("fadlan dooro luqada");
            System.out.println("1. English");
            System.out.println("2. Somali");
            int languageChoice = sc.nextInt();
            if (languageChoice == 1) {
                System.out.println("you have sucessfully changed your language");
            } else {
                System.out.println("waxa ku guleysatay ina badasho luqada");
            }

        } else if (option == 3) {
            System.out.println("fadlan gali mobilka lumay");
            String lostMobile = sc.next();
            if (lostMobile.startsWith("61") && lostMobile.length() == 9) {
                System.out.println("fadlan geli pink");
                int enteredPin = sc.nextInt();
                if (enteredPin == securePin) {
                    System.out.println("howsha wa lagu guleystay");
                } else {
                    System.out.println("pink wa qaldanyahy");
                }
            } else {
                System.out.println("numberka wa qaldanyahay");
            }

        } else if (option == 4) {
            System.out.println("fadlan gali mobilka lambarka lacagta ku qaladay");
            String mobileNumber = sc.next();
            if (!mobileNumber.startsWith("61") || mobileNumber.length() != 9) {
                System.out.println("numberka wu qaldanyahay");
                return;
            }
            System.out.println("fadlan gali lacagta aad xireyso");
            double amount = sc.nextDouble();
            if (amount <= 0) {
                System.out.println("lacagta wa iney ka weynata 0");
                return;
            }
            if (amount > walletBalance) {
                System.out.println("Haraagagu kuguma filna!");
                return;
            }
            System.out.println("fadlan geli pin");
            int enteredPin = sc.nextInt();
            if (enteredPin != securePin) {
                System.out.println("pink wa qalad");
                return;
            }
            walletBalance -= amount;
            System.out.println("$" + amount + " si guul ah ayaa lagu xiray " + mobileNumber + ". Haraagaaga cusub: $" + walletBalance);

        } else if (option == 5) {
            System.out.println("fadlan gali aqoonsiga lacag dirida");
            int identityNumber = sc.nextInt();
            if (identityNumber < 0) {
                System.out.println("aqoonsiga kama yaran karo 0");
                return;
            }
            System.out.println("aqonsiga waa " + identityNumber);
        }
    }

    public static void payBillService() {
        System.out.println("bill payment");
        System.out.println("1. ituss haraga billka");
        System.out.println("2. wada bixi billka");
        System.out.println("3. qayb bixi billka");
        System.out.println("4. EXIT");
        System.out.println("doorosho");
        int option = sc.nextInt();

        if (option == 1) {
            System.out.println("fadlan gali bill reference number");
            int referenceNumber = sc.nextInt();
            System.out.println("Bill reference: " + referenceNumber + " | Lacagta haray: $" + walletBalance);

        } else if (option == 2) {
            System.out.println("fadlan geli lacagta oo dhan");
            double amount = sc.nextDouble();
            if (amount <= 0) {
                System.out.println("lacagta waa iney ka weynata 0");
                return;
            }
            if (amount > walletBalance) {
                System.out.println("haraagagu kuguma filna");
                return;
            }
            System.out.println("fadlan geli pin");
            int enteredPin = sc.nextInt();
            if (enteredPin != securePin) {
                System.out.println("pink wa qalad");
                return;
            }
            walletBalance -= amount;
            System.out.println("billka oo dhan $" + amount + " si guul ah ayaa lagu bixiyay. Haraagaaga cusub: $" + walletBalance);

        } else if (option == 3) {
            System.out.println("fadlan geli qaybtaada");
            double amount = sc.nextDouble();
            if (amount <= 0) {
                System.out.println("lacagta waa iney ka weynata 0");
                return;
            }
            if (amount > walletBalance) {
                System.out.println("haraagagu kuguma filna");
                return;
            }
            System.out.println("fadlan geli pin");
            int enteredPin = sc.nextInt();
            if (enteredPin != securePin) {
                System.out.println("pink wa qalad");
                return;
            }
            walletBalance -= amount;
            System.out.println("qayb $" + amount + " si guul ah ayaa lagu bixiyay. Haraagaaga cusub: $" + walletBalance);
        }
    }
}