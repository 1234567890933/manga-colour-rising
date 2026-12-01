.class public final Lc/d/b/a/e/d/u0;
.super Lc/d/b/a/e/d/u4;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/f6;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/d/b/a/e/d/u0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/d/u4<",
        "Lc/d/b/a/e/d/u0;",
        "Lc/d/b/a/e/d/u0$a;",
        ">;",
        "Lc/d/b/a/e/d/f6;"
    }
.end annotation


# static fields
.field private static final zzm:Lc/d/b/a/e/d/u0;

.field private static volatile zzn:Lc/d/b/a/e/d/l6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/l6<",
            "Lc/d/b/a/e/d/u0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private zzc:I

.field private zzd:J

.field private zze:Ljava/lang/String;

.field private zzf:I

.field private zzg:Lc/d/b/a/e/d/b5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/b5<",
            "Lc/d/b/a/e/d/v0;",
            ">;"
        }
    .end annotation
.end field

.field private zzh:Lc/d/b/a/e/d/b5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/b5<",
            "Lc/d/b/a/e/d/t0;",
            ">;"
        }
    .end annotation
.end field

.field private zzi:Lc/d/b/a/e/d/b5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/b5<",
            "Lc/d/b/a/e/d/k0;",
            ">;"
        }
    .end annotation
.end field

.field private zzj:Ljava/lang/String;

.field private zzk:Z

.field private zzl:Lc/d/b/a/e/d/b5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/b5<",
            "Lc/d/b/a/e/d/p1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/d/u0;

    invoke-direct {v0}, Lc/d/b/a/e/d/u0;-><init>()V

    sput-object v0, Lc/d/b/a/e/d/u0;->zzm:Lc/d/b/a/e/d/u0;

    const-class v1, Lc/d/b/a/e/d/u0;

    invoke-static {v1, v0}, Lc/d/b/a/e/d/u4;->o(Ljava/lang/Class;Lc/d/b/a/e/d/u4;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lc/d/b/a/e/d/u4;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lc/d/b/a/e/d/u0;->zze:Ljava/lang/String;

    .line 1
    sget-object v1, Lc/d/b/a/e/d/o6;->e:Lc/d/b/a/e/d/o6;

    .line 2
    iput-object v1, p0, Lc/d/b/a/e/d/u0;->zzg:Lc/d/b/a/e/d/b5;

    iput-object v1, p0, Lc/d/b/a/e/d/u0;->zzh:Lc/d/b/a/e/d/b5;

    iput-object v1, p0, Lc/d/b/a/e/d/u0;->zzi:Lc/d/b/a/e/d/b5;

    iput-object v0, p0, Lc/d/b/a/e/d/u0;->zzj:Ljava/lang/String;

    iput-object v1, p0, Lc/d/b/a/e/d/u0;->zzl:Lc/d/b/a/e/d/b5;

    return-void
.end method

.method public static C()Lc/d/b/a/e/d/u0$a;
    .locals 1

    sget-object v0, Lc/d/b/a/e/d/u0;->zzm:Lc/d/b/a/e/d/u0;

    invoke-virtual {v0}, Lc/d/b/a/e/d/u4;->p()Lc/d/b/a/e/d/u4$b;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/d/u0$a;

    return-object v0
.end method

.method public static D()Lc/d/b/a/e/d/u0;
    .locals 1

    sget-object v0, Lc/d/b/a/e/d/u0;->zzm:Lc/d/b/a/e/d/u0;

    return-object v0
.end method

.method public static synthetic E()Lc/d/b/a/e/d/u0;
    .locals 1

    sget-object v0, Lc/d/b/a/e/d/u0;->zzm:Lc/d/b/a/e/d/u0;

    return-object v0
.end method

.method public static s(Lc/d/b/a/e/d/u0;)V
    .locals 1

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    sget-object v0, Lc/d/b/a/e/d/o6;->e:Lc/d/b/a/e/d/o6;

    .line 3
    iput-object v0, p0, Lc/d/b/a/e/d/u0;->zzi:Lc/d/b/a/e/d/b5;

    return-void
.end method

.method public static t(Lc/d/b/a/e/d/u0;ILc/d/b/a/e/d/t0;)V
    .locals 2

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lc/d/b/a/e/d/u0;->zzh:Lc/d/b/a/e/d/b5;

    invoke-interface {v0}, Lc/d/b/a/e/d/b5;->zza()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lc/d/b/a/e/d/u4;->k(Lc/d/b/a/e/d/b5;)Lc/d/b/a/e/d/b5;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/d/u0;->zzh:Lc/d/b/a/e/d/b5;

    :cond_0
    iget-object p0, p0, Lc/d/b/a/e/d/u0;->zzh:Lc/d/b/a/e/d/b5;

    invoke-interface {p0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final A()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc/d/b/a/e/d/k0;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/d/u0;->zzi:Lc/d/b/a/e/d/b5;

    return-object v0
.end method

.method public final B()Z
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u0;->zzk:Z

    return v0
.end method

.method public final m(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object p2, Lc/d/b/a/e/d/x0;->a:[I

    const/4 p3, 0x1

    sub-int/2addr p1, p3

    aget p1, p2, p1

    const/4 p2, 0x0

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    return-object p2

    :pswitch_1
    invoke-static {p3}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1

    :pswitch_2
    sget-object p1, Lc/d/b/a/e/d/u0;->zzn:Lc/d/b/a/e/d/l6;

    if-nez p1, :cond_1

    const-class p2, Lc/d/b/a/e/d/u0;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lc/d/b/a/e/d/u0;->zzn:Lc/d/b/a/e/d/l6;

    if-nez p1, :cond_0

    new-instance p1, Lc/d/b/a/e/d/u4$a;

    sget-object p3, Lc/d/b/a/e/d/u0;->zzm:Lc/d/b/a/e/d/u0;

    invoke-direct {p1, p3}, Lc/d/b/a/e/d/u4$a;-><init>(Lc/d/b/a/e/d/u4;)V

    sput-object p1, Lc/d/b/a/e/d/u0;->zzn:Lc/d/b/a/e/d/l6;

    :cond_0
    monitor-exit p2

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    :goto_0
    return-object p1

    :pswitch_3
    sget-object p1, Lc/d/b/a/e/d/u0;->zzm:Lc/d/b/a/e/d/u0;

    return-object p1

    :pswitch_4
    const/16 p1, 0xe

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const-string v0, "zzc"

    aput-object v0, p1, p2

    const-string p2, "zzd"

    aput-object p2, p1, p3

    const/4 p2, 0x2

    const-string p3, "zze"

    aput-object p3, p1, p2

    const/4 p2, 0x3

    const-string p3, "zzf"

    aput-object p3, p1, p2

    const/4 p2, 0x4

    const-string p3, "zzg"

    aput-object p3, p1, p2

    const/4 p2, 0x5

    const-class p3, Lc/d/b/a/e/d/v0;

    aput-object p3, p1, p2

    const/4 p2, 0x6

    const-string p3, "zzh"

    aput-object p3, p1, p2

    const/4 p2, 0x7

    const-class p3, Lc/d/b/a/e/d/t0;

    aput-object p3, p1, p2

    const/16 p2, 0x8

    const-string p3, "zzi"

    aput-object p3, p1, p2

    const/16 p2, 0x9

    const-class p3, Lc/d/b/a/e/d/k0;

    aput-object p3, p1, p2

    const/16 p2, 0xa

    const-string p3, "zzj"

    aput-object p3, p1, p2

    const/16 p2, 0xb

    const-string p3, "zzk"

    aput-object p3, p1, p2

    const/16 p2, 0xc

    const-string p3, "zzl"

    aput-object p3, p1, p2

    const/16 p2, 0xd

    const-class p3, Lc/d/b/a/e/d/p1;

    aput-object p3, p1, p2

    const-string p2, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0004\u0000\u0001\u1002\u0000\u0002\u1008\u0001\u0003\u1004\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u1008\u0003\u0008\u1007\u0004\t\u001b"

    sget-object p3, Lc/d/b/a/e/d/u0;->zzm:Lc/d/b/a/e/d/u0;

    .line 1
    new-instance v0, Lc/d/b/a/e/d/q6;

    invoke-direct {v0, p3, p2, p1}, Lc/d/b/a/e/d/q6;-><init>(Lc/d/b/a/e/d/e6;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v0

    .line 2
    :pswitch_5
    new-instance p1, Lc/d/b/a/e/d/u0$a;

    invoke-direct {p1, p2}, Lc/d/b/a/e/d/u0$a;-><init>(Lc/d/b/a/e/d/x0;)V

    return-object p1

    :pswitch_6
    new-instance p1, Lc/d/b/a/e/d/u0;

    invoke-direct {p1}, Lc/d/b/a/e/d/u0;-><init>()V

    return-object p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final r(I)Lc/d/b/a/e/d/t0;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u0;->zzh:Lc/d/b/a/e/d/b5;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/d/t0;

    return-object p1
.end method

.method public final u()Z
    .locals 2

    iget v0, p0, Lc/d/b/a/e/d/u0;->zzc:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final v()J
    .locals 2

    iget-wide v0, p0, Lc/d/b/a/e/d/u0;->zzd:J

    return-wide v0
.end method

.method public final w()Z
    .locals 1

    iget v0, p0, Lc/d/b/a/e/d/u0;->zzc:I

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final x()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u0;->zze:Ljava/lang/String;

    return-object v0
.end method

.method public final y()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc/d/b/a/e/d/v0;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/d/u0;->zzg:Lc/d/b/a/e/d/b5;

    return-object v0
.end method

.method public final z()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u0;->zzh:Lc/d/b/a/e/d/b5;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method
