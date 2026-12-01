.class public final Lc/d/b/a/e/a/iq2;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/iq2;",
        "Lc/d/b/a/e/a/fq2;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzl:Lc/d/b/a/e/a/iq2;


# instance fields
.field private zzb:I

.field private zze:Lc/d/b/a/e/a/f52;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/f52<",
            "Lc/d/b/a/e/a/eq2;",
            ">;"
        }
    .end annotation
.end field

.field private zzf:I

.field private zzg:I

.field private zzh:J

.field private zzi:Ljava/lang/String;

.field private zzj:Ljava/lang/String;

.field private zzk:J


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/iq2;

    invoke-direct {v0}, Lc/d/b/a/e/a/iq2;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/iq2;->zzl:Lc/d/b/a/e/a/iq2;

    const-class v1, Lc/d/b/a/e/a/iq2;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    .line 1
    sget-object v0, Lc/d/b/a/e/a/k62;->e:Lc/d/b/a/e/a/k62;

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/a/iq2;->zze:Lc/d/b/a/e/a/f52;

    const-string v0, ""

    iput-object v0, p0, Lc/d/b/a/e/a/iq2;->zzi:Ljava/lang/String;

    iput-object v0, p0, Lc/d/b/a/e/a/iq2;->zzj:Ljava/lang/String;

    return-void
.end method

.method public static synthetic A(Lc/d/b/a/e/a/iq2;J)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/iq2;->zzb:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lc/d/b/a/e/a/iq2;->zzb:I

    iput-wide p1, p0, Lc/d/b/a/e/a/iq2;->zzh:J

    return-void
.end method

.method public static synthetic B(Lc/d/b/a/e/a/iq2;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lc/d/b/a/e/a/iq2;->zzb:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lc/d/b/a/e/a/iq2;->zzb:I

    iput-object p1, p0, Lc/d/b/a/e/a/iq2;->zzi:Ljava/lang/String;

    return-void
.end method

.method public static synthetic C(Lc/d/b/a/e/a/iq2;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lc/d/b/a/e/a/iq2;->zzb:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, Lc/d/b/a/e/a/iq2;->zzb:I

    iput-object p1, p0, Lc/d/b/a/e/a/iq2;->zzj:Ljava/lang/String;

    return-void
.end method

.method public static synthetic D(Lc/d/b/a/e/a/iq2;J)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/iq2;->zzb:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lc/d/b/a/e/a/iq2;->zzb:I

    iput-wide p1, p0, Lc/d/b/a/e/a/iq2;->zzk:J

    return-void
.end method

.method public static v()Lc/d/b/a/e/a/fq2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/iq2;->zzl:Lc/d/b/a/e/a/iq2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/fq2;

    return-object v0
.end method

.method public static synthetic w()Lc/d/b/a/e/a/iq2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/iq2;->zzl:Lc/d/b/a/e/a/iq2;

    return-object v0
.end method

.method public static synthetic x(Lc/d/b/a/e/a/iq2;Ljava/lang/Iterable;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/iq2;->zze:Lc/d/b/a/e/a/f52;

    invoke-interface {v0}, Lc/d/b/a/e/a/f52;->zza()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lc/d/b/a/e/a/x42;->l(Lc/d/b/a/e/a/f52;)Lc/d/b/a/e/a/f52;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/iq2;->zze:Lc/d/b/a/e/a/f52;

    :cond_0
    iget-object p0, p0, Lc/d/b/a/e/a/iq2;->zze:Lc/d/b/a/e/a/f52;

    invoke-static {p1, p0}, Lc/d/b/a/e/a/h32;->h(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic y(Lc/d/b/a/e/a/iq2;I)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/iq2;->zzb:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lc/d/b/a/e/a/iq2;->zzb:I

    iput p1, p0, Lc/d/b/a/e/a/iq2;->zzf:I

    return-void
.end method

.method public static synthetic z(Lc/d/b/a/e/a/iq2;I)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/iq2;->zzb:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lc/d/b/a/e/a/iq2;->zzb:I

    iput p1, p0, Lc/d/b/a/e/a/iq2;->zzg:I

    return-void
.end method


# virtual methods
.method public final u(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    add-int/lit8 p1, p1, -0x1

    const/4 p2, 0x1

    if-eqz p1, :cond_4

    const/4 p3, 0x5

    const/4 v0, 0x4

    const/4 v1, 0x3

    const/4 v2, 0x2

    if-eq p1, v2, :cond_3

    if-eq p1, v1, :cond_2

    const/4 p2, 0x0

    if-eq p1, v0, :cond_1

    if-eq p1, p3, :cond_0

    return-object p2

    :cond_0
    sget-object p1, Lc/d/b/a/e/a/iq2;->zzl:Lc/d/b/a/e/a/iq2;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/fq2;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/fq2;-><init>(Lc/d/b/a/e/a/do2;)V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/iq2;

    invoke-direct {p1}, Lc/d/b/a/e/a/iq2;-><init>()V

    return-object p1

    :cond_3
    const/16 p1, 0x9

    new-array p1, p1, [Ljava/lang/Object;

    const/4 v3, 0x0

    const-string v4, "zzb"

    aput-object v4, p1, v3

    const-string v3, "zze"

    aput-object v3, p1, p2

    const-class p2, Lc/d/b/a/e/a/eq2;

    aput-object p2, p1, v2

    const-string p2, "zzf"

    aput-object p2, p1, v1

    const-string p2, "zzg"

    aput-object p2, p1, v0

    const-string p2, "zzh"

    aput-object p2, p1, p3

    const/4 p2, 0x6

    const-string p3, "zzi"

    aput-object p3, p1, p2

    const/4 p2, 0x7

    const-string p3, "zzj"

    aput-object p3, p1, p2

    const/16 p2, 0x8

    const-string p3, "zzk"

    aput-object p3, p1, p2

    sget-object p2, Lc/d/b/a/e/a/iq2;->zzl:Lc/d/b/a/e/a/iq2;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u001b\u0002\u1004\u0000\u0003\u1004\u0001\u0004\u1002\u0002\u0005\u1008\u0003\u0006\u1008\u0004\u0007\u1002\u0005"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
