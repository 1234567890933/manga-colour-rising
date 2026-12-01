.class public final Lc/d/b/a/e/a/kz1;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/kz1;",
        "Lc/d/b/a/e/a/jz1;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzg:Lc/d/b/a/e/a/kz1;


# instance fields
.field private zzb:Lc/d/b/a/e/a/sz1;

.field private zze:Lc/d/b/a/e/a/fz1;

.field private zzf:I


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/kz1;

    invoke-direct {v0}, Lc/d/b/a/e/a/kz1;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/kz1;->zzg:Lc/d/b/a/e/a/kz1;

    const-class v1, Lc/d/b/a/e/a/kz1;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    return-void
.end method

.method public static y()Lc/d/b/a/e/a/kz1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/kz1;->zzg:Lc/d/b/a/e/a/kz1;

    return-object v0
.end method

.method public static synthetic z()Lc/d/b/a/e/a/kz1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/kz1;->zzg:Lc/d/b/a/e/a/kz1;

    return-object v0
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

    if-eq p1, p2, :cond_1

    const/4 p2, 0x5

    if-eq p1, p2, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    sget-object p1, Lc/d/b/a/e/a/kz1;->zzg:Lc/d/b/a/e/a/kz1;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/jz1;

    invoke-direct {p1}, Lc/d/b/a/e/a/jz1;-><init>()V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/kz1;

    invoke-direct {p1}, Lc/d/b/a/e/a/kz1;-><init>()V

    return-object p1

    :cond_3
    new-array p1, p3, [Ljava/lang/Object;

    const/4 p3, 0x0

    const-string v1, "zzb"

    aput-object v1, p1, p3

    const-string p3, "zze"

    aput-object p3, p1, p2

    const-string p2, "zzf"

    aput-object p2, p1, v0

    sget-object p2, Lc/d/b/a/e/a/kz1;->zzg:Lc/d/b/a/e/a/kz1;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\t\u0003\u000c"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final v()Lc/d/b/a/e/a/sz1;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/kz1;->zzb:Lc/d/b/a/e/a/sz1;

    if-nez v0, :cond_0

    invoke-static {}, Lc/d/b/a/e/a/sz1;->y()Lc/d/b/a/e/a/sz1;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final w()Lc/d/b/a/e/a/fz1;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/kz1;->zze:Lc/d/b/a/e/a/fz1;

    if-nez v0, :cond_0

    invoke-static {}, Lc/d/b/a/e/a/fz1;->w()Lc/d/b/a/e/a/fz1;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final x()Lc/d/b/a/e/a/dz1;
    .locals 2

    iget v0, p0, Lc/d/b/a/e/a/kz1;->zzf:I

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    .line 1
    :cond_0
    sget-object v0, Lc/d/b/a/e/a/dz1;->f:Lc/d/b/a/e/a/dz1;

    goto :goto_0

    :cond_1
    sget-object v0, Lc/d/b/a/e/a/dz1;->e:Lc/d/b/a/e/a/dz1;

    goto :goto_0

    :cond_2
    sget-object v0, Lc/d/b/a/e/a/dz1;->d:Lc/d/b/a/e/a/dz1;

    goto :goto_0

    :cond_3
    sget-object v0, Lc/d/b/a/e/a/dz1;->c:Lc/d/b/a/e/a/dz1;

    :goto_0
    if-nez v0, :cond_4

    .line 2
    sget-object v0, Lc/d/b/a/e/a/dz1;->g:Lc/d/b/a/e/a/dz1;

    :cond_4
    return-object v0
.end method
