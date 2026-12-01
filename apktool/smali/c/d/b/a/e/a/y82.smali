.class public final Lc/d/b/a/e/a/y82;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/y82;",
        "Lc/d/b/a/e/a/x82;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzo:Lc/d/b/a/e/a/y82;


# instance fields
.field private zzb:I

.field private zze:I

.field private zzf:Ljava/lang/String;

.field private zzg:Lc/d/b/a/e/a/k82;

.field private zzh:Lc/d/b/a/e/a/o82;

.field private zzi:I

.field private zzj:Lc/d/b/a/e/a/b52;

.field private zzk:Ljava/lang/String;

.field private zzl:I

.field private zzm:Lc/d/b/a/e/a/f52;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/f52<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private zzn:B


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/y82;

    invoke-direct {v0}, Lc/d/b/a/e/a/y82;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/y82;->zzo:Lc/d/b/a/e/a/y82;

    const-class v1, Lc/d/b/a/e/a/y82;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    const/4 v0, 0x2

    iput-byte v0, p0, Lc/d/b/a/e/a/y82;->zzn:B

    const-string v0, ""

    iput-object v0, p0, Lc/d/b/a/e/a/y82;->zzf:Ljava/lang/String;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/y42;->e:Lc/d/b/a/e/a/y42;

    .line 2
    iput-object v1, p0, Lc/d/b/a/e/a/y82;->zzj:Lc/d/b/a/e/a/b52;

    iput-object v0, p0, Lc/d/b/a/e/a/y82;->zzk:Ljava/lang/String;

    .line 3
    sget-object v0, Lc/d/b/a/e/a/k62;->e:Lc/d/b/a/e/a/k62;

    .line 4
    iput-object v0, p0, Lc/d/b/a/e/a/y82;->zzm:Lc/d/b/a/e/a/f52;

    return-void
.end method

.method public static synthetic A(Lc/d/b/a/e/a/y82;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lc/d/b/a/e/a/y82;->zzb:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lc/d/b/a/e/a/y82;->zzb:I

    iput-object p1, p0, Lc/d/b/a/e/a/y82;->zzf:Ljava/lang/String;

    return-void
.end method

.method public static synthetic B(Lc/d/b/a/e/a/y82;Lc/d/b/a/e/a/k82;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lc/d/b/a/e/a/y82;->zzg:Lc/d/b/a/e/a/k82;

    iget p1, p0, Lc/d/b/a/e/a/y82;->zzb:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Lc/d/b/a/e/a/y82;->zzb:I

    return-void
.end method

.method public static C(Lc/d/b/a/e/a/y82;Lc/d/b/a/e/a/w82;)V
    .locals 0

    .line 1
    iget p1, p1, Lc/d/b/a/e/a/w82;->b:I

    .line 2
    iput p1, p0, Lc/d/b/a/e/a/y82;->zzl:I

    iget p1, p0, Lc/d/b/a/e/a/y82;->zzb:I

    or-int/lit8 p1, p1, 0x40

    iput p1, p0, Lc/d/b/a/e/a/y82;->zzb:I

    return-void
.end method

.method public static synthetic D(Lc/d/b/a/e/a/y82;Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lc/d/b/a/e/a/y82;->zzm:Lc/d/b/a/e/a/f52;

    invoke-interface {v0}, Lc/d/b/a/e/a/f52;->zza()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lc/d/b/a/e/a/x42;->l(Lc/d/b/a/e/a/f52;)Lc/d/b/a/e/a/f52;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/y82;->zzm:Lc/d/b/a/e/a/f52;

    :cond_0
    iget-object p0, p0, Lc/d/b/a/e/a/y82;->zzm:Lc/d/b/a/e/a/f52;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public static x()Lc/d/b/a/e/a/x82;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/y82;->zzo:Lc/d/b/a/e/a/y82;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/x82;

    return-object v0
.end method

.method public static synthetic y()Lc/d/b/a/e/a/y82;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/y82;->zzo:Lc/d/b/a/e/a/y82;

    return-object v0
.end method

.method public static synthetic z(Lc/d/b/a/e/a/y82;I)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/y82;->zzb:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lc/d/b/a/e/a/y82;->zzb:I

    iput p1, p0, Lc/d/b/a/e/a/y82;->zze:I

    return-void
.end method


# virtual methods
.method public final u(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    add-int/lit8 p1, p1, -0x1

    if-eqz p1, :cond_5

    const/4 p3, 0x1

    const/4 v0, 0x0

    const/4 v1, 0x5

    const/4 v2, 0x4

    const/4 v3, 0x3

    const/4 v4, 0x2

    if-eq p1, v4, :cond_4

    if-eq p1, v3, :cond_3

    const/4 v3, 0x0

    if-eq p1, v2, :cond_2

    if-eq p1, v1, :cond_1

    if-nez p2, :cond_0

    move p3, v0

    :cond_0
    iput-byte p3, p0, Lc/d/b/a/e/a/y82;->zzn:B

    return-object v3

    :cond_1
    sget-object p1, Lc/d/b/a/e/a/y82;->zzo:Lc/d/b/a/e/a/y82;

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/x82;

    invoke-direct {p1, v3}, Lc/d/b/a/e/a/x82;-><init>(Lc/d/b/a/e/a/y72;)V

    return-object p1

    :cond_3
    new-instance p1, Lc/d/b/a/e/a/y82;

    invoke-direct {p1}, Lc/d/b/a/e/a/y82;-><init>()V

    return-object p1

    :cond_4
    const/16 p1, 0xb

    new-array p1, p1, [Ljava/lang/Object;

    const-string p2, "zzb"

    aput-object p2, p1, v0

    const-string p2, "zze"

    aput-object p2, p1, p3

    const-string p2, "zzf"

    aput-object p2, p1, v4

    const-string p2, "zzg"

    aput-object p2, p1, v3

    const-string p2, "zzh"

    aput-object p2, p1, v2

    const-string p2, "zzi"

    aput-object p2, p1, v1

    const/4 p2, 0x6

    const-string p3, "zzj"

    aput-object p3, p1, p2

    const/4 p2, 0x7

    const-string p3, "zzk"

    aput-object p3, p1, p2

    const/16 p2, 0x8

    const-string p3, "zzl"

    aput-object p3, p1, p2

    const/16 p2, 0x9

    sget-object p3, Lc/d/b/a/e/a/v82;->a:Lc/d/b/a/e/a/a52;

    aput-object p3, p1, p2

    const/16 p2, 0xa

    const-string p3, "zzm"

    aput-object p3, p1, p2

    sget-object p2, Lc/d/b/a/e/a/y82;->zzo:Lc/d/b/a/e/a/y82;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0003\u0001\u1504\u0000\u0002\u1008\u0001\u0003\u1409\u0002\u0004\u1409\u0003\u0005\u1004\u0004\u0006\u0016\u0007\u1008\u0005\u0008\u100c\u0006\t\u001a"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_5
    iget-byte p1, p0, Lc/d/b/a/e/a/y82;->zzn:B

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final v()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/y82;->zzf:Ljava/lang/String;

    return-object v0
.end method

.method public final w()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/y82;->zzm:Lc/d/b/a/e/a/f52;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method
