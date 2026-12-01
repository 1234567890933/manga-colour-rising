.class public final Lc/d/b/a/e/a/so2;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/so2;",
        "Lc/d/b/a/e/a/ko2;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zze:Lc/d/b/a/e/a/so2;


# instance fields
.field private zzb:Lc/d/b/a/e/a/f52;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/f52<",
            "Lc/d/b/a/e/a/jo2;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/so2;

    invoke-direct {v0}, Lc/d/b/a/e/a/so2;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/so2;->zze:Lc/d/b/a/e/a/so2;

    const-class v1, Lc/d/b/a/e/a/so2;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    .line 1
    sget-object v0, Lc/d/b/a/e/a/k62;->e:Lc/d/b/a/e/a/k62;

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/a/so2;->zzb:Lc/d/b/a/e/a/f52;

    return-void
.end method

.method public static v()Lc/d/b/a/e/a/ko2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/so2;->zze:Lc/d/b/a/e/a/so2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ko2;

    return-object v0
.end method

.method public static synthetic w()Lc/d/b/a/e/a/so2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/so2;->zze:Lc/d/b/a/e/a/so2;

    return-object v0
.end method

.method public static synthetic x(Lc/d/b/a/e/a/so2;Lc/d/b/a/e/a/jo2;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/so2;->zzb:Lc/d/b/a/e/a/f52;

    invoke-interface {v0}, Lc/d/b/a/e/a/f52;->zza()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lc/d/b/a/e/a/x42;->l(Lc/d/b/a/e/a/f52;)Lc/d/b/a/e/a/f52;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/so2;->zzb:Lc/d/b/a/e/a/f52;

    :cond_0
    iget-object p0, p0, Lc/d/b/a/e/a/so2;->zzb:Lc/d/b/a/e/a/f52;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method


# virtual methods
.method public final u(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    add-int/lit8 p1, p1, -0x1

    const/4 p2, 0x1

    if-eqz p1, :cond_4

    const/4 p3, 0x2

    if-eq p1, p3, :cond_3

    const/4 p2, 0x3

    if-eq p1, p2, :cond_2

    const/4 p2, 0x4

    const/4 p3, 0x0

    if-eq p1, p2, :cond_1

    const/4 p2, 0x5

    if-eq p1, p2, :cond_0

    return-object p3

    :cond_0
    sget-object p1, Lc/d/b/a/e/a/so2;->zze:Lc/d/b/a/e/a/so2;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/ko2;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/ko2;-><init>(Lc/d/b/a/e/a/do2;)V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/so2;

    invoke-direct {p1}, Lc/d/b/a/e/a/so2;-><init>()V

    return-object p1

    :cond_3
    new-array p1, p3, [Ljava/lang/Object;

    const/4 p3, 0x0

    const-string v0, "zzb"

    aput-object v0, p1, p3

    const-class p3, Lc/d/b/a/e/a/jo2;

    aput-object p3, p1, p2

    sget-object p2, Lc/d/b/a/e/a/so2;->zze:Lc/d/b/a/e/a/so2;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
