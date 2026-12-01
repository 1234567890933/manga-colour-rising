.class public Lcom/google/firebase/installations/FirebaseInstallationsRegistrar;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/d/g/g;


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic lambda$getComponents$0(Lc/d/d/g/e;)Lc/d/d/k/d;
    .locals 4

    new-instance v0, Lc/d/d/k/c;

    const-class v1, Lc/d/d/c;

    invoke-interface {p0, v1}, Lc/d/d/g/e;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/d/c;

    const-class v2, Lc/d/d/m/f;

    invoke-interface {p0, v2}, Lc/d/d/g/e;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/d/m/f;

    const-class v3, Lc/d/d/i/c;

    invoke-interface {p0, v3}, Lc/d/d/g/e;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lc/d/d/i/c;

    invoke-direct {v0, v1, v2, p0}, Lc/d/d/k/c;-><init>(Lc/d/d/c;Lc/d/d/m/f;Lc/d/d/i/c;)V

    return-object v0
.end method


# virtual methods
.method public getComponents()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc/d/d/g/d<",
            "*>;>;"
        }
    .end annotation

    const/4 v0, 0x2

    new-array v0, v0, [Lc/d/d/g/d;

    const-class v1, Lc/d/d/k/d;

    invoke-static {v1}, Lc/d/d/g/d;->a(Ljava/lang/Class;)Lc/d/d/g/d$b;

    move-result-object v1

    const-class v2, Lc/d/d/c;

    .line 1
    new-instance v3, Lc/d/d/g/o;

    const/4 v4, 0x1

    const/4 v5, 0x0

    invoke-direct {v3, v2, v4, v5}, Lc/d/d/g/o;-><init>(Ljava/lang/Class;II)V

    .line 2
    invoke-virtual {v1, v3}, Lc/d/d/g/d$b;->a(Lc/d/d/g/o;)Lc/d/d/g/d$b;

    const-class v2, Lc/d/d/i/c;

    .line 3
    new-instance v3, Lc/d/d/g/o;

    invoke-direct {v3, v2, v4, v5}, Lc/d/d/g/o;-><init>(Ljava/lang/Class;II)V

    .line 4
    invoke-virtual {v1, v3}, Lc/d/d/g/d$b;->a(Lc/d/d/g/o;)Lc/d/d/g/d$b;

    const-class v2, Lc/d/d/m/f;

    .line 5
    new-instance v3, Lc/d/d/g/o;

    invoke-direct {v3, v2, v4, v5}, Lc/d/d/g/o;-><init>(Ljava/lang/Class;II)V

    .line 6
    invoke-virtual {v1, v3}, Lc/d/d/g/d$b;->a(Lc/d/d/g/o;)Lc/d/d/g/d$b;

    sget-object v2, Lc/d/d/k/f;->a:Lc/d/d/k/f;

    invoke-virtual {v1, v2}, Lc/d/d/g/d$b;->c(Lc/d/d/g/f;)Lc/d/d/g/d$b;

    invoke-virtual {v1}, Lc/d/d/g/d$b;->b()Lc/d/d/g/d;

    move-result-object v1

    aput-object v1, v0, v5

    const-string v1, "fire-installations"

    const-string v2, "16.3.2"

    invoke-static {v1, v2}, Lc/d/b/b/a;->d(Ljava/lang/String;Ljava/lang/String;)Lc/d/d/g/d;

    move-result-object v1

    aput-object v1, v0, v4

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
