.class public final Lc/d/b/a/e/a/t02;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/t02;",
        "Lc/d/b/a/e/a/s02;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzh:Lc/d/b/a/e/a/t02;


# instance fields
.field private zzb:Ljava/lang/String;

.field private zze:I

.field private zzf:I

.field private zzg:I


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/t02;

    invoke-direct {v0}, Lc/d/b/a/e/a/t02;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/t02;->zzh:Lc/d/b/a/e/a/t02;

    const-class v1, Lc/d/b/a/e/a/t02;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lc/d/b/a/e/a/t02;->zzb:Ljava/lang/String;

    return-void
.end method

.method public static A(Lc/d/b/a/e/a/t02;Lc/d/b/a/e/a/g12;)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lc/d/b/a/e/a/g12;->h:Lc/d/b/a/e/a/g12;

    if-eq p1, v0, :cond_0

    iget p1, p1, Lc/d/b/a/e/a/g12;->b:I

    .line 2
    iput p1, p0, Lc/d/b/a/e/a/t02;->zzg:I

    return-void

    .line 3
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Can\'t get the number of an unknown enum value."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static v()Lc/d/b/a/e/a/s02;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/t02;->zzh:Lc/d/b/a/e/a/t02;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/s02;

    return-object v0
.end method

.method public static synthetic w()Lc/d/b/a/e/a/t02;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/t02;->zzh:Lc/d/b/a/e/a/t02;

    return-object v0
.end method

.method public static synthetic x(Lc/d/b/a/e/a/t02;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lc/d/b/a/e/a/t02;->zzb:Ljava/lang/String;

    return-void
.end method

.method public static y(Lc/d/b/a/e/a/t02;Lc/d/b/a/e/a/h02;)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lc/d/b/a/e/a/h02;->g:Lc/d/b/a/e/a/h02;

    if-eq p1, v0, :cond_0

    iget p1, p1, Lc/d/b/a/e/a/h02;->b:I

    .line 2
    iput p1, p0, Lc/d/b/a/e/a/t02;->zze:I

    return-void

    .line 3
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Can\'t get the number of an unknown enum value."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static synthetic z(Lc/d/b/a/e/a/t02;I)V
    .locals 0

    iput p1, p0, Lc/d/b/a/e/a/t02;->zzf:I

    return-void
.end method


# virtual methods
.method public final u(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    add-int/lit8 p1, p1, -0x1

    const/4 p2, 0x1

    if-eqz p1, :cond_4

    const/4 p3, 0x4

    const/4 v0, 0x3

    const/4 v1, 0x2

    if-eq p1, v1, :cond_3

    if-eq p1, v0, :cond_2

    const/4 p2, 0x0

    if-eq p1, p3, :cond_1

    const/4 p3, 0x5

    if-eq p1, p3, :cond_0

    return-object p2

    :cond_0
    sget-object p1, Lc/d/b/a/e/a/t02;->zzh:Lc/d/b/a/e/a/t02;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/s02;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/s02;-><init>(Lc/d/b/a/e/a/q02;)V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/t02;

    invoke-direct {p1}, Lc/d/b/a/e/a/t02;-><init>()V

    return-object p1

    :cond_3
    new-array p1, p3, [Ljava/lang/Object;

    const/4 p3, 0x0

    const-string v2, "zzb"

    aput-object v2, p1, p3

    const-string p3, "zze"

    aput-object p3, p1, p2

    const-string p2, "zzf"

    aput-object p2, p1, v1

    const-string p2, "zzg"

    aput-object p2, p1, v0

    sget-object p2, Lc/d/b/a/e/a/t02;->zzh:Lc/d/b/a/e/a/t02;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0208\u0002\u000c\u0003\u000b\u0004\u000c"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
