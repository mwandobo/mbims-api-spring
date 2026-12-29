STARTER TEMPLATE

Installation 

    you can use this to start your own project by running .sh command and giving some parameters
    while in root directory to rename it to your desired project name by just running a command

    ./scripts-to-run/setup.sh <<package_name>> <<MainClassName>>
    ./scripts-to-run/setup.sh  com.mycompany.myapp>  MyApp

to add feature 
Remember to use camelCase incase of naming eg assetCategory

    ./scripts-to-run/add-feature.sh --name department --plural s
    ./scripts-to-run/add-feature.sh --name position --plural s --parent administration

    feature name can be as follow
        normal name like
            user
        other names can be like 
            newUser
            new_user
            new user
    parent name (where a feature can reside)
        normal name like
            management
        other names can be like 
            newManagement
            new_management
            new management

so far we have handled s es ies so far
  

to add property (normal)

    ./scripts-to-run/add-simple-property.sh --feature department --name code --type String --mandatory true


    # Simple
    ./scripts-to-run/add-simple-property.sh --feature department --name code --type String
    
    # With complex names
    ./scripts-to-run/add-simple-property.sh --feature newDepartment --name basicSalary --type BigDecimal
    
    # With parent
    ./scripts-to-run/add-simple-property.sh --feature position --name monthlySalary --type BigDecimal --parent administration
    
    # With spaces
    ./scripts-to-run/add-simple-property.sh --feature "new department" --name dateOfJoining --type LocalDate --parent hr



to add property (foreign key)

    ./scripts-to-run/add-foreign-property.sh --feature position --name department_id--mandatory true --reference department --parent administration

to remove a feature

    ./scripts-to-run/remove-feature.sh --feature newUser
    ./scripts-to-run/remove-feature.sh --feature "new user" --parent newManagement
    ./scripts-to-run/remove-feature.sh --feature new_department --parent administration


to remove a property

    # 1. Simple case - no parent
    ./scripts-to-run/remove-property.sh --feature department --name code
    
    # 2. With parent
    ./scripts-to-run/remove-property.sh --feature department --name code --parent administration
    
    # 3. Complex feature name
    ./scripts-to-run/remove-property.sh --feature newUser --name yearlyDate --parent newManagement
    
    # 4. With spaces in names
    ./scripts-to-run/remove-property.sh --feature "new user" --name "date of birth" --parent "hr module"

to remove a foreign property

    ./scripts-to-run/remove-foreign-property.sh --feature position --name department_id --reference department --parent administration


to log just import @Slf4j

    then log as below
    log.info("Creating user...");
    log.debug("Debug details here");
    log.warn("Something might be wrong");
    log.error("Something went wrong");
    log.info("User ID: {}", userId);
    log.info("Payload: {}", new ObjectMapper().writeValueAsString(payload));


    to run a gradle project 
    ./gradlew bootRun


to reset the table CALL SYSPROC.ADMIN_CMD('REORG TABLE PROFITS.CUSTOMER');





db2 "REORG TABLE PROFITS.GLI_TRX_EXTRACT ALLOW NO ACCESS"


db2 "RUNSTATS ON TABLE PROFITS.GLI_TRX_EXTRACT
WITH DISTRIBUTION AND DETAILED INDEXES ALL
ALLOW WRITE ACCESS"


db2 "CREATE INDEX PROFITS.IDX_GLI_TRX_CUST_ID ON PROFITS.GLI_TRX_EXTRACT (CUST_ID)"
db2 "CREATE INDEX PROFITS.IDX_GLI_TRX_CUST_DATE ON PROFITS.GLI_TRX_EXTRACT (CUST_ID, TRN_DATE DESC)"
db2 "CREATE INDEX PROFITS.IDX_GLI_TRX_EXTERNAL_GL ON PROFITS.GLI_TRX_EXTRACT (EXTERNAL_GLACCOUNT)"



To format date 

          dto.setCreatedAt(DateFormatterUtil.format(entity.getCreatedAt()));
          dto.setDateOfBirth(DateFormatterUtil.format(entity.getDateOfBirth()));

to apply sort to a table check employee implementation like below

makesure the repository implements

        public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> , JpaSpecificationExecutor<EmployeeEntity> {


public PagedResponse<DepartmentResponseDTO> findAll(PaginationRequest pagination, String search) {
Specification<DepartmentEntity> spec = Specs.and(
Specs.notDeleted(),
Specs.searchLike(search, "name", "description")
);

    return pagedQueryService.findAll(
            repository,
            spec,
            pagination,
            DepartmentEntity.class,
            DepartmentEntity::getId,
            DepartmentResponseDTO::fromEntity,
            DepartmentResponseDTO::setApprovalStatus,
            Set.of("id", "name", "createdAt", "updatedAt")
    );
}


to handle error during build 


    UPDATE MBIMS.employee e
    SET unit_id = NULL
    WHERE unit_id IS NOT NULL
    AND NOT EXISTS (SELECT 1 FROM MBIMS.unit u WHERE u.id = e.unit_id);
    
    UPDATE MBIMS.transaction t
    SET customer_id = NULL
    WHERE customer_id IS NOT NULL
    AND NOT EXISTS (SELECT 1 FROM MBIMS.customer c WHERE c.id = t.customer_id);

to send email in background enable the send via queue in the application properties

smtp mwalimu bank




# email settings
spring.mail.host=mwalimubank-co-tz.mail.protection.outlook.com
spring.mail.port=25
spring.mail.username=apps@mwalimubank.co.tz
spring.mail.password=YOUR_PASSWORD

spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
spring.mail.properties.mail.smtp.starttls.required=true
spring.mail.properties.mail.smtp.ssl.enable=false

spring.front.end.url=http://localhost:3000

























<ThemeProvider>
                <AuthenticatedApp>
                    <HydrationZustand>
                        <GlobalContextProvider>
                            <div className="flex flex-col min-h-screen">
                                <Header />
                                <div className="flex flex-1 flex-col md:flex-row w-full text-foreground">
                                    <Sidebar />
                                    <MainComponentWrapper>{children}</MainComponentWrapper>
                                </div>
                                <Footer />
                                <SlideOverRender />
                                <ToastContainer />
                            </div>
                        </GlobalContextProvider>
                    </HydrationZustand>
                </AuthenticatedApp>
            </ThemeProvider>








"use client";

import React from "react";
import { useGlobalContextHook } from "@/hooks/useGlobalContextHook";
import { ArrowLeftFromLine, ArrowRightFromLine } from "lucide-react";

interface Props {
children: React.ReactNode;
}

function MainComponentWrapper({ children }: Props) {
const { state, dispatch } = useGlobalContextHook();
const { isSideBarHidden } = state;

    const toggleSideBar = () => {
        dispatch({ type: "UPDATE_HIDE_SIDEBAR" });
    };

    return (
        <div className="md:flex w-full flex-col relative">
            <button
                onClick={toggleSideBar}
                className="hidden md:flex absolute top-3 left-3 z-10 p-1.5 rounded-md
          bg-button-bg text-button-text border border-button-border
          hover:bg-button-hover-bg hover:text-button-hover-text
          shadow-sm transition"
                aria-label={isSideBarHidden ? "Show sidebar" : "Hide sidebar"}
            >
                {isSideBarHidden ? (
                    <ArrowRightFromLine size={20} strokeWidth={2} />
                ) : (
                    <ArrowLeftFromLine size={20} strokeWidth={2} />
                )}
            </button>

            <div className="bg-main-bg pt-6 pb-2 px-4 md:w-[75vw] lg:w-full">
                <div
                    className="bg-main-content-bg text-foreground border border-main-content-border
            p-3 w-full h-[85.7vh] overflow-auto rounded-md"
                >
                    {children}
                </div>
            </div>
        </div>
    );
}

export default MainComponentWrapper;











function Sidebar() {
const {state, dispatch} = useGlobalContextHook()
const {isSideBarHidden} = state
const collapsed = isSideBarHidden

    const toggleSideBar = () => {
        dispatch({type: "UPDATE_HIDE_SIDEBAR"})
    }

    return (
        <div
            className={`
    fixed inset-y-0 left-0 z-40
    h-[88.9vh]
    transition-all duration-300 ease-in-out
    border-t border-sidebar-border

    /* clip only when expanded; collapsed must show flyouts */
    ${collapsed ? "overflow-visible" : "overflow-hidden"}

    w-64
    ${collapsed ? "-translate-x-full" : "translate-x-0"}

    md:relative md:flex-shrink-0 md:translate-x-0 md:opacity-100
    ${collapsed ? "md:w-16 md:min-w-16" : "md:w-56 lg:w-64"}
`}
>
<div className="h-full w-full bg-sidebar-bg text-sidebar-text">
<div className="ms-4 mt-4 -mb-8 md:hidden">
<button onClick={toggleSideBar} className="mt-2">
<ArrowLeftFromLine size={32} className="text-gray-400" strokeWidth={2}/>
</button>
</div>

                <div className={`h-full w-full ${collapsed ? "px-1" : "px-2"}`}>
                    <div
                        className={`
                            flex flex-col h-full w-full pt-10 pb-4 pe-2 scrollbar-thin
                            ${collapsed ? "overflow-visible" : "overflow-y-auto overflow-x-hidden"}
                          `}
                    >
                        {items.map(
                            (item) =>
                                checkPermissions(item?.permission) && (
                                    <SidebarItem key={item.path} item={item}/>
                                )
                        )}
                    </div>
                </div>
            </div>
        </div>
    )
}

export default Sidebar



















"use client";

import React, { useEffect, useState } from "react";
import { useRouter } from "next/navigation";
import { useGlobalContextHook } from "@/hooks/useGlobalContextHook";
import ProfileDropdown from "@/components/dropdown/profile-dropdown.component";
import NotificationComponent from "@/components/notification/notification-component";
import { Menu, X } from "lucide-react";
import {
getValueFromLocalStorage,
removeValueFromLocalStorage,
} from "@/utils/local-storage.util";
import ThemeSwitcherComponent from "@/components/header/theme-switcher-component";

type Theme = "brand" | "light" | "dark";

const LOGO_BY_THEME: Record<Theme, string> = {
brand: "/logo2.png",      // full color
light: "/logo.png",     // dark logo for white header
dark: "/logo.png",      // light logo for dark header
};

function getCurrentTheme(): Theme {
if (typeof document === "undefined") return "brand";
const root = document.documentElement;
if (root.classList.contains("dark")) return "dark";
if (root.classList.contains("light")) return "light";
return "brand";
}

function Header() {
const router = useRouter();
const token = getValueFromLocalStorage("token") || "";
const { state, dispatch } = useGlobalContextHook();
const { currentUser, isSideBarHidden } = state;
const [theme, setTheme] = useState<Theme>("brand");

    useEffect(() => {
        const userInfo = token
            ? JSON.parse(getValueFromLocalStorage("user"))
            : null;
        if (userInfo) {
            dispatch({ type: "SET_CURRENT_USER", payload: userInfo });
        }

        // initial theme
        setTheme(getCurrentTheme());

        // react when Settings (or anyone) changes the class on <html>
        const observer = new MutationObserver(() => {
            setTheme(getCurrentTheme());
        });

        observer.observe(document.documentElement, {
            attributes: true,
            attributeFilter: ["class"],
        });

        return () => observer.disconnect();
    }, []);

    const handleLogout = () => {
        try {
            removeValueFromLocalStorage("user");
            removeValueFromLocalStorage("token");
            router.push("/login");
        } catch (error) {
            console.error("Error during logout:", error);
        }
    };

    const toggleSideBar = () => {
        dispatch({
            type: "UPDATE_HIDE_SIDEBAR",
            payload: !isSideBarHidden,
        });
    };

    return (
        <nav className="w-full flex justify-between p-2 py-3 bg-header-bg text-header-text">
            <div className="flex items-center md:ps-8">
                <button onClick={toggleSideBar} className="me-3 md:hidden">
                    {isSideBarHidden ? (
                        <Menu size={32} strokeWidth={2} className="text-header-text/70" />
                    ) : (
                        <X size={32} strokeWidth={2} className="text-header-text" />
                    )}
                </button>

                <img
                    src={LOGO_BY_THEME[theme]}
                    alt="logo"
                    className="h-10 w-auto"
                />
            </div>

            <div className="flex items-center justify-end gap-2 me-4">
                <ThemeSwitcherComponent />
                <NotificationComponent />
                <ProfileDropdown
                    user={currentUser}
                    handleLogout={handleLogout}
                />
            </div>
        </nav>
    );
}

export default Header;