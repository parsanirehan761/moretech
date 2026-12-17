package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.BusinessCenter
import androidx.compose.material.icons.rounded.Handshake
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.SupportAgent
import com.example.R

object MoretechRepository {

    const val COMPANY_NAME = "Moretech"
    const val TAGLINE = "More Tech. More Growth."
    const val LOCATION_SHORT = "Austin, Texas • USA"
    const val ADDRESS_FULL = "408 Congress Ave, Suite 300, Austin, TX 78701"
    const val CONTACT_EMAIL = "hello@moretech.io"
    const val CONTACT_PHONE_DISPLAY = "+1 (512) 555-0194"
    const val WHATSAPP_URL = "https://wa.me/15125550194?text=Hi%20Moretech%2C%20I%27d%20like%20to%20request%20a%20free%20quote."
    const val MAPS_URI = "geo:30.2666,-97.7429?q=408+Congress+Ave,+Austin,+TX+78701"

    val heroBannerRes: Int = R.drawable.img_hero_moretech_1796836149600

    val targetSegments = listOf("Small & Medium Businesses", "Startups", "Schools & Academies")

    val stats = listOf(
        CompanyStat("48+", "Projects Shipped"),
        CompanyStat("99.9%", "Managed Uptime"),
        CompanyStat("5", "Senior Specialists"),
        CompanyStat("24h", "Support Response")
    )

    val whyChooseUs = listOf(
        WhyChooseItem(
            title = "Built for Growth, Not Bloat",
            description = "Every line of code and interface decision focuses on faster workflows, higher conversions, and zero unnecessary complexity.",
            icon = Icons.Rounded.RocketLaunch
        ),
        WhyChooseItem(
            title = "Direct Access to the 5-Person Team",
            description = "Work straight with the designers and engineers building your product—never routed through layers of account managers.",
            icon = Icons.Rounded.Handshake
        ),
        WhyChooseItem(
            title = "Fast Load Times & Security First",
            description = "SEO-friendly architecture, encrypted data flows, automated backups, and accessibility standards baked in from day one.",
            icon = Icons.Rounded.Security
        ),
        WhyChooseItem(
            title = "Long-Term IT Partnership",
            description = "From initial launch to campus Wi-Fi, staff onboarding, and feature scaling, we stay beside you as your tech partner.",
            icon = Icons.Rounded.Speed
        )
    )

    val services = listOf(
        ServiceItem(
            id = "web",
            title = "Website Development",
            shortSummary = "High-speed, SEO-optimized websites and portals that convert visitors.",
            description = "Custom responsive company websites, school portals, and SaaS landing pages engineered for Core Web Vitals, accessibility, and effortless content updates.",
            deliverables = listOf("Responsive Mobile-First UI", "Technical SEO & Analytics", "CMS & Fast Cloud Hosting"),
            idealFor = "SMBs, Startups & Schools",
            icon = Icons.Rounded.Language
        ),
        ServiceItem(
            id = "mobile",
            title = "Mobile Apps",
            shortSummary = "Native Android & cross-platform apps built for daily reliability.",
            description = "Intuitive mobile apps for customer booking, student attendance, delivery tracking, and startup MVPs with offline resilience and push alerts.",
            deliverables = listOf("Android & iOS Delivery", "Play Store & App Store Launch", "Real-Time Sync & Notifications"),
            idealFor = "Startups & Growing Brands",
            icon = Icons.Rounded.PhoneAndroid
        ),
        ServiceItem(
            id = "software",
            title = "Custom Business Software",
            shortSummary = "Tailored ERP, CRM, invoicing, and school administration systems.",
            description = "Replace messy spreadsheets with purpose-built internal tools covering inventory, staff scheduling, student records, and automated reporting.",
            deliverables = listOf("Role-Based Dashboards", "Automated PDF & CSV Reports", "Legacy Data Migration"),
            idealFor = "SMBs & Educational Institutions",
            icon = Icons.Rounded.BusinessCenter
        ),
        ServiceItem(
            id = "ecommerce",
            title = "E-Commerce",
            shortSummary = "Frictionless online stores with local & global payment gateways.",
            description = "Conversion-focused storefronts with real-time stock control, mobile checkout, order tracking, and POS integration for retail teams.",
            deliverables = listOf("Custom Storefront & Cart", "Stripe / PayPal / Local Pay", "Inventory & Order Alerts"),
            idealFor = "Retailers & D2C Brands",
            icon = Icons.Rounded.ShoppingBag
        ),
        ServiceItem(
            id = "uiux",
            title = "UI/UX Design",
            shortSummary = "Clean interfaces, user flows, and clickable prototypes users love.",
            description = "Human-centered research, wireframing, and scalable design systems crafted to reduce onboarding friction and boost engagement.",
            deliverables = listOf("User Journey Mapping", "Interactive Figma Prototypes", "Accessible Design Systems"),
            idealFor = "Product Teams & Rebrands",
            icon = Icons.Rounded.Brush
        ),
        ServiceItem(
            id = "itsupport",
            title = "IT Support",
            shortSummary = "Proactive cloud management, office networks, and rapid helpdesk.",
            description = "Reliable IT infrastructure setup, Microsoft 365 / Google Workspace administration, endpoint security, and on-call troubleshooting.",
            deliverables = listOf("Network & Cloud Setup", "Automated Daily Backups", "Priority Helpdesk & Audits"),
            idealFor = "Offices, Clinics & Schools",
            icon = Icons.Rounded.SupportAgent
        )
    )

    val teamMembers = listOf(
        TeamMember(
            id = "david",
            name = "David Morales",
            role = "Founder & Lead Systems Architect",
            specialty = "Full-Stack Architecture & Strategy",
            bio = "10+ years designing resilient cloud software and guiding small businesses and schools through practical digital transformation.",
            initials = "DM"
        ),
        TeamMember(
            id = "priya",
            name = "Priya Nair",
            role = "Principal UI/UX Designer",
            specialty = "Design Systems & Accessibility",
            bio = "Crafts clean, human-friendly digital interfaces with sharp visual hierarchy and measurable usability gains across web and mobile.",
            initials = "PN"
        ),
        TeamMember(
            id = "marcus",
            name = "Marcus Vance",
            role = "Senior Mobile & Frontend Engineer",
            specialty = "Kotlin, Compose & Modern Web",
            bio = "Builds silky-smooth Android apps and high-speed React/Next.js frontends engineered for mobile-first performance.",
            initials = "MV"
        ),
        TeamMember(
            id = "elena",
            name = "Elena Rostova",
            role = "Backend & Cloud Infrastructure Lead",
            specialty = "APIs, Databases & DevSecOps",
            bio = "Specializes in scalable PostgreSQL/Node backends, automated CI/CD pipelines, and zero-downtime cloud deployments.",
            initials = "ER"
        ),
        TeamMember(
            id = "tariq",
            name = "Tariq Hassan",
            role = "E-Commerce & IT Support Specialist",
            specialty = "Storefronts, Networks & Helpdesk",
            bio = "Partners directly with retail owners and school IT coordinators to keep storefronts converting and networks rock-solid.",
            initials = "TH"
        )
    )

    val portfolioProjects = listOf(
        PortfolioProject(
            id = "oakridge",
            title = "Oakridge Campus Portal",
            clientName = "Oakridge Preparatory Academy",
            category = "Schools",
            summary = "Unified parent-teacher portal, daily digital attendance, timetable scheduling, and automated tuition invoicing for 1,200+ students.",
            impactMetric = "68% less admin paperwork",
            techStack = listOf("Next.js", "Kotlin", "PostgreSQL", "Tailwind CSS"),
            imageRes = R.drawable.img_portfolio_school_1796836150355
        ),
        PortfolioProject(
            id = "veranda",
            title = "Veranda Living Storefront",
            clientName = "Veranda Home & Goods",
            category = "SMB",
            summary = "Mobile-first e-commerce web app and inventory sync engine for a multi-location furniture studio with 1-tap checkout.",
            impactMetric = "+42% mobile conversion",
            techStack = listOf("React", "Stripe", "Node.js", "Shopify API"),
            imageRes = R.drawable.img_portfolio_commerce_1796836150932
        ),
        PortfolioProject(
            id = "coreflow",
            title = "CoreFlow Inventory & ERP",
            clientName = "CoreFlow Logistics Group",
            category = "SMB",
            summary = "Custom warehouse stock tracker, supplier purchase automation, and live executive revenue analytics across 4 regional hubs.",
            impactMetric = "3.4x faster order dispatch",
            techStack = listOf("TypeScript", "GraphQL", "Docker", "AWS"),
            imageRes = R.drawable.img_portfolio_erp_1796836151085
        ),
        PortfolioProject(
            id = "pulsepay",
            title = "PulsePay Campus & Club App",
            clientName = "PulsePay EdTech Startup",
            category = "Startups",
            summary = "Native Android companion app enabling cashless cafeteria passes, club event ticketing, and instant guardian balance alerts.",
            impactMetric = "14,000+ active student passes",
            techStack = listOf("Kotlin", "Jetpack Compose", "REST API", "Firebase"),
            imageRes = null
        )
    )

    val processSteps = listOf(
        ProcessStep(
            stepNumber = 1,
            title = "Discovery & Roadmap",
            duration = "Week 1",
            description = "We audit your current workflow, clarify goals, and map out exact features, timeline, and fixed-scope pricing.",
            keyOutput = "Project Scope & Architecture Blueprint"
        ),
        ProcessStep(
            stepNumber = 2,
            title = "UI/UX Wireframes & Prototype",
            duration = "Weeks 2–3",
            description = "Our designer creates interactive mobile and desktop screens so you can click through every flow before coding starts.",
            keyOutput = "Clickable Design Prototype"
        ),
        ProcessStep(
            stepNumber = 3,
            title = "Agile Build & Weekly Demos",
            duration = "Weeks 3–6",
            description = "We ship working builds every Friday, test across real devices, and refine details based on your team's feedback.",
            keyOutput = "Production-Ready Staging Build"
        ),
        ProcessStep(
            stepNumber = 4,
            title = "Launch, Training & IT Care",
            duration = "Week 7 & Ongoing",
            description = "We handle domain, app store, or cloud deployment, train your staff, and stay on call for updates and IT support.",
            keyOutput = "Live Launch + 30-Day Warranty"
        )
    )

    val pricingPackages = listOf(
        PricingPackage(
            id = "starter_web",
            name = "Launchpad Website",
            audience = "Small Businesses & Schools",
            priceRange = "From $1,450",
            timeline = "2–3 Weeks",
            isHighlighted = false,
            features = listOf(
                "Up to 6 custom responsive pages",
                "Mobile-first UI/UX & SEO setup",
                "Contact form + WhatsApp integration",
                "SSL, analytics & 30-day support"
            )
        ),
        PricingPackage(
            id = "growth_product",
            name = "Growth Web / Mobile App",
            audience = "Startups & Scaling SMBs",
            priceRange = "From $4,200",
            timeline = "5–8 Weeks",
            isHighlighted = true,
            features = listOf(
                "Custom React web app or Android app",
                "Dedicated UI/UX design system",
                "User accounts, payments & admin panel",
                "Automated testing & cloud deployment"
            )
        ),
        PricingPackage(
            id = "custom_it",
            name = "Custom Software & IT Retainer",
            audience = "Established Teams & Campuses",
            priceRange = "Custom Quote",
            timeline = "Flexible Sprints",
            isHighlighted = false,
            features = listOf(
                "Bespoke ERP, CRM, or school portal",
                "Monthly IT support & security audits",
                "Priority 24h SLA response time",
                "Dedicated Moretech engineering squad"
            )
        )
    )

    val testimonials = listOf(
        Testimonial(
            id = "t1",
            quote = "Moretech replaced three separate spreadsheets with one clean campus portal. Parents and teachers adopted it in a single week.",
            author = "Rachel Bennett",
            roleAndCompany = "Principal, Oakridge Preparatory Academy",
            segment = "School"
        ),
        Testimonial(
            id = "t2",
            quote = "Having direct access to David and Priya meant zero wasted meetings. Our online store load speed doubled and mobile orders jumped 42%.",
            author = "Carlos Mendez",
            roleAndCompany = "Co-Founder, Veranda Living",
            segment = "SMB"
        ),
        Testimonial(
            id = "t3",
            quote = "They took our napkin sketch to a Play Store-ready Android app in six weeks—on budget and with rock-solid documentation.",
            author = "Hannah Brooks",
            roleAndCompany = "CEO, PulsePay EdTech",
            segment = "Startup"
        )
    )
}
