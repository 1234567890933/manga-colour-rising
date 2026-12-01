.class public final synthetic Lc/d/d/k/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/d/g/f;


# static fields
.field public static final a:Lc/d/d/k/f;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/d/k/f;

    invoke-direct {v0}, Lc/d/d/k/f;-><init>()V

    sput-object v0, Lc/d/d/k/f;->a:Lc/d/d/k/f;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lc/d/d/g/e;)Ljava/lang/Object;
    .locals 0

    invoke-static {p1}, Lcom/google/firebase/installations/FirebaseInstallationsRegistrar;->lambda$getComponents$0(Lc/d/d/g/e;)Lc/d/d/k/d;

    move-result-object p1

    return-object p1
.end method
