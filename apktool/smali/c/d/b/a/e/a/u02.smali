.class public final Lc/d/b/a/e/a/u02;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/u02;",
        "Lc/d/b/a/e/a/r02;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzf:Lc/d/b/a/e/a/u02;


# instance fields
.field private zzb:I

.field private zze:Lc/d/b/a/e/a/f52;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/f52<",
            "Lc/d/b/a/e/a/t02;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/u02;

    invoke-direct {v0}, Lc/d/b/a/e/a/u02;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/u02;->zzf:Lc/d/b/a/e/a/u02;

    const-class v1, Lc/d/b/a/e/a/u02;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    .line 1
    sget-object v0, Lc/d/b/a/e/a/k62;->e:Lc/d/b/a/e/a/k62;

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/a/u02;->zze:Lc/d/b/a/e/a/f52;

    return-void
.end method

.method public static v()Lc/d/b/a/e/a/r02;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/u02;->zzf:Lc/d/b/a/e/a/u02;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/r02;

    return-object v0
.end method

.method public static synthetic w()Lc/d/b/a/e/a/u02;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/u02;->zzf:Lc/d/b/a/e/a/u02;

    return-object v0
.end method

.method public static synthetic x(Lc/d/b/a/e/a/u02;I)V
    .locals 0

    iput p1, p0, Lc/d/b/a/e/a/u02;->zzb:I

    return-void
.end method

.method public static synthetic y(Lc/d/b/a/e/a/u02;Lc/d/b/a/e/a/t02;)V
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lc/d/b/a/e/a/u02;->zze:Lc/d/b/a/e/a/f52;

    invoke-interface {v0}, Lc/d/b/a/e/a/f52;->zza()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lc/d/b/a/e/a/x42;->l(Lc/d/b/a/e/a/f52;)Lc/d/b/a/e/a/f52;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/u02;->zze:Lc/d/b/a/e/a/f52;

    :cond_0
    iget-object p0, p0, Lc/d/b/a/e/a/u02;->zze:Lc/d/b/a/e/a/f52;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method


# virtual methods
.method public final u(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    add-int/lit8 p1, p1, -0x1

    const/4 p2, 0x1

    if-eqz p1, :cond_4

    const/4 p3, 0x3

    const/4 v0, 0x2

    if-eq p1, v0, :cond_3

    if-eq p1, p3, :cond_2

    const/4 p2, 0x4

    const/4 p3, 0x0

    if-eq p1, p2, :cond_1

    const/4 p2, 0x5

    if-eq p1, p2, :cond_0

    return-object p3

    :cond_0
    sget-object p1, Lc/d/b/a/e/a/u02;->zzf:Lc/d/b/a/e/a/u02;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/r02;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/r02;-><init>(Lc/d/b/a/e/a/q02;)V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/u02;

    invoke-direct {p1}, Lc/d/b/a/e/a/u02;-><init>()V

    return-object p1

    :cond_3
    new-array p1, p3, [Ljava/lang/Object;

    const/4 p3, 0x0

    const-string v1, "zzb"

    aput-object v1, p1, p3

    const-string p3, "zze"

    aput-object p3, p1, p2

    const-class p2, Lc/d/b/a/e/a/t02;

    aput-object p2, p1, v0

    sget-object p2, Lc/d/b/a/e/a/u02;->zzf:Lc/d/b/a/e/a/u02;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
