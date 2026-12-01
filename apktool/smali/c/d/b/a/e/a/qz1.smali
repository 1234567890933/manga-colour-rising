.class public final Lc/d/b/a/e/a/qz1;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/qz1;",
        "Lc/d/b/a/e/a/pz1;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzh:Lc/d/b/a/e/a/qz1;


# instance fields
.field private zzb:I

.field private zze:Lc/d/b/a/e/a/kz1;

.field private zzf:Lc/d/b/a/e/a/x32;

.field private zzg:Lc/d/b/a/e/a/x32;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/qz1;

    invoke-direct {v0}, Lc/d/b/a/e/a/qz1;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/qz1;->zzh:Lc/d/b/a/e/a/qz1;

    const-class v1, Lc/d/b/a/e/a/qz1;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    sget-object v0, Lc/d/b/a/e/a/x32;->c:Lc/d/b/a/e/a/x32;

    iput-object v0, p0, Lc/d/b/a/e/a/qz1;->zzf:Lc/d/b/a/e/a/x32;

    iput-object v0, p0, Lc/d/b/a/e/a/qz1;->zzg:Lc/d/b/a/e/a/x32;

    return-void
.end method

.method public static A()Lc/d/b/a/e/a/pz1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/qz1;->zzh:Lc/d/b/a/e/a/qz1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/pz1;

    return-object v0
.end method

.method public static B()Lc/d/b/a/e/a/qz1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/qz1;->zzh:Lc/d/b/a/e/a/qz1;

    return-object v0
.end method

.method public static synthetic C()Lc/d/b/a/e/a/qz1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/qz1;->zzh:Lc/d/b/a/e/a/qz1;

    return-object v0
.end method

.method public static synthetic D(Lc/d/b/a/e/a/qz1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lc/d/b/a/e/a/qz1;->zzb:I

    return-void
.end method

.method public static synthetic F(Lc/d/b/a/e/a/qz1;Lc/d/b/a/e/a/kz1;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lc/d/b/a/e/a/qz1;->zze:Lc/d/b/a/e/a/kz1;

    return-void
.end method

.method public static synthetic G(Lc/d/b/a/e/a/qz1;Lc/d/b/a/e/a/x32;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/qz1;->zzf:Lc/d/b/a/e/a/x32;

    return-void
.end method

.method public static synthetic H(Lc/d/b/a/e/a/qz1;Lc/d/b/a/e/a/x32;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/qz1;->zzg:Lc/d/b/a/e/a/x32;

    return-void
.end method

.method public static z(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/qz1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/qz1;->zzh:Lc/d/b/a/e/a/qz1;

    invoke-static {v0, p0, p1}, Lc/d/b/a/e/a/x42;->n(Lc/d/b/a/e/a/x42;Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/x42;

    move-result-object p0

    check-cast p0, Lc/d/b/a/e/a/qz1;

    return-object p0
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
    sget-object p1, Lc/d/b/a/e/a/qz1;->zzh:Lc/d/b/a/e/a/qz1;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/pz1;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/pz1;-><init>(Lc/d/b/a/e/a/oz1;)V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/qz1;

    invoke-direct {p1}, Lc/d/b/a/e/a/qz1;-><init>()V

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

    sget-object p2, Lc/d/b/a/e/a/qz1;->zzh:Lc/d/b/a/e/a/qz1;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n\u0004\n"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final v()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/qz1;->zzb:I

    return v0
.end method

.method public final w()Lc/d/b/a/e/a/kz1;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/qz1;->zze:Lc/d/b/a/e/a/kz1;

    if-nez v0, :cond_0

    invoke-static {}, Lc/d/b/a/e/a/kz1;->y()Lc/d/b/a/e/a/kz1;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final x()Lc/d/b/a/e/a/x32;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/qz1;->zzf:Lc/d/b/a/e/a/x32;

    return-object v0
.end method

.method public final y()Lc/d/b/a/e/a/x32;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/qz1;->zzg:Lc/d/b/a/e/a/x32;

    return-object v0
.end method
