.class public final Lc/d/b/a/e/a/zp2;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/zp2;",
        "Lc/d/b/a/e/a/up2;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzg:Lc/d/b/a/e/a/zp2;


# instance fields
.field private zzb:I

.field private zze:I

.field private zzf:I


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/zp2;

    invoke-direct {v0}, Lc/d/b/a/e/a/zp2;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/zp2;->zzg:Lc/d/b/a/e/a/zp2;

    const-class v1, Lc/d/b/a/e/a/zp2;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    return-void
.end method

.method public static A()Lc/d/b/a/e/a/zp2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/zp2;->zzg:Lc/d/b/a/e/a/zp2;

    return-object v0
.end method

.method public static synthetic B()Lc/d/b/a/e/a/zp2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/zp2;->zzg:Lc/d/b/a/e/a/zp2;

    return-object v0
.end method

.method public static C(Lc/d/b/a/e/a/zp2;Lc/d/b/a/e/a/yp2;)V
    .locals 0

    .line 1
    iget p1, p1, Lc/d/b/a/e/a/yp2;->b:I

    .line 2
    iput p1, p0, Lc/d/b/a/e/a/zp2;->zze:I

    iget p1, p0, Lc/d/b/a/e/a/zp2;->zzb:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lc/d/b/a/e/a/zp2;->zzb:I

    return-void
.end method

.method public static D(Lc/d/b/a/e/a/zp2;Lc/d/b/a/e/a/wp2;)V
    .locals 0

    .line 1
    iget p1, p1, Lc/d/b/a/e/a/wp2;->b:I

    .line 2
    iput p1, p0, Lc/d/b/a/e/a/zp2;->zzf:I

    iget p1, p0, Lc/d/b/a/e/a/zp2;->zzb:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lc/d/b/a/e/a/zp2;->zzb:I

    return-void
.end method

.method public static z()Lc/d/b/a/e/a/up2;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/zp2;->zzg:Lc/d/b/a/e/a/zp2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/up2;

    return-object v0
.end method


# virtual methods
.method public final u(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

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
    sget-object p1, Lc/d/b/a/e/a/zp2;->zzg:Lc/d/b/a/e/a/zp2;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/up2;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/up2;-><init>(Lc/d/b/a/e/a/do2;)V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/zp2;

    invoke-direct {p1}, Lc/d/b/a/e/a/zp2;-><init>()V

    return-object p1

    :cond_3
    new-array p1, p3, [Ljava/lang/Object;

    const/4 p3, 0x0

    const-string v3, "zzb"

    aput-object v3, p1, p3

    const-string p3, "zze"

    aput-object p3, p1, p2

    sget-object p2, Lc/d/b/a/e/a/xp2;->a:Lc/d/b/a/e/a/a52;

    aput-object p2, p1, v2

    const-string p2, "zzf"

    aput-object p2, p1, v1

    sget-object p2, Lc/d/b/a/e/a/vp2;->a:Lc/d/b/a/e/a/a52;

    aput-object p2, p1, v0

    sget-object p2, Lc/d/b/a/e/a/zp2;->zzg:Lc/d/b/a/e/a/zp2;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u100c\u0000\u0002\u100c\u0001"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final v()Z
    .locals 2

    iget v0, p0, Lc/d/b/a/e/a/zp2;->zzb:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final w()Lc/d/b/a/e/a/yp2;
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/zp2;->zze:I

    invoke-static {v0}, Lc/d/b/a/e/a/yp2;->d(I)Lc/d/b/a/e/a/yp2;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/yp2;->c:Lc/d/b/a/e/a/yp2;

    :cond_0
    return-object v0
.end method

.method public final x()Z
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/zp2;->zzb:I

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final y()Lc/d/b/a/e/a/wp2;
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/zp2;->zzf:I

    invoke-static {v0}, Lc/d/b/a/e/a/wp2;->d(I)Lc/d/b/a/e/a/wp2;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/wp2;->c:Lc/d/b/a/e/a/wp2;

    :cond_0
    return-object v0
.end method
