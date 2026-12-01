.class public Lc/d/b/a/b/i/d;
.super Lc/d/b/a/b/i/k/a;
.source ""


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/b/i/d;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:I

.field public final c:I

.field public d:I

.field public e:Ljava/lang/String;

.field public f:Landroid/os/IBinder;

.field public g:[Lcom/google/android/gms/common/api/Scope;

.field public h:Landroid/os/Bundle;

.field public i:Landroid/accounts/Account;

.field public j:[Lc/d/b/a/b/c;

.field public k:[Lc/d/b/a/b/c;

.field public l:Z

.field public m:I

.field public n:Z

.field public final o:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/b/i/c0;

    invoke-direct {v0}, Lc/d/b/a/b/i/c0;-><init>()V

    sput-object v0, Lc/d/b/a/b/i/d;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(IIILjava/lang/String;Landroid/os/IBinder;[Lcom/google/android/gms/common/api/Scope;Landroid/os/Bundle;Landroid/accounts/Account;[Lc/d/b/a/b/c;[Lc/d/b/a/b/c;ZIZLjava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput p1, p0, Lc/d/b/a/b/i/d;->b:I

    iput p2, p0, Lc/d/b/a/b/i/d;->c:I

    iput p3, p0, Lc/d/b/a/b/i/d;->d:I

    const-string p2, "com.google.android.gms"

    invoke-virtual {p2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    iput-object p2, p0, Lc/d/b/a/b/i/d;->e:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p4, p0, Lc/d/b/a/b/i/d;->e:Ljava/lang/String;

    :goto_0
    const/4 p2, 0x2

    if-ge p1, p2, :cond_3

    const/4 p1, 0x0

    if-eqz p5, :cond_2

    .line 1
    sget p2, Lc/d/b/a/b/i/f$a;->b:I

    const-string p2, "com.google.android.gms.common.internal.IAccountAccessor"

    invoke-interface {p5, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of p3, p2, Lc/d/b/a/b/i/f;

    if-eqz p3, :cond_1

    check-cast p2, Lc/d/b/a/b/i/f;

    goto :goto_1

    :cond_1
    new-instance p2, Lc/d/b/a/b/i/i0;

    invoke-direct {p2, p5}, Lc/d/b/a/b/i/i0;-><init>(Landroid/os/IBinder;)V

    .line 2
    :goto_1
    sget p3, Lc/d/b/a/b/i/a;->c:I

    if-eqz p2, :cond_2

    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    move-result-wide p3

    :try_start_0
    invoke-interface {p2}, Lc/d/b/a/b/i/f;->a()Landroid/accounts/Account;

    move-result-object p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    :try_start_1
    const-string p2, "AccountAccessor"

    const-string p5, "Remote account accessor probably died"

    invoke-static {p2, p5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_2
    invoke-static {p3, p4}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    goto :goto_4

    :goto_3
    invoke-static {p3, p4}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    throw p1

    .line 3
    :cond_2
    :goto_4
    iput-object p1, p0, Lc/d/b/a/b/i/d;->i:Landroid/accounts/Account;

    goto :goto_5

    :cond_3
    iput-object p5, p0, Lc/d/b/a/b/i/d;->f:Landroid/os/IBinder;

    iput-object p8, p0, Lc/d/b/a/b/i/d;->i:Landroid/accounts/Account;

    :goto_5
    iput-object p6, p0, Lc/d/b/a/b/i/d;->g:[Lcom/google/android/gms/common/api/Scope;

    iput-object p7, p0, Lc/d/b/a/b/i/d;->h:Landroid/os/Bundle;

    iput-object p9, p0, Lc/d/b/a/b/i/d;->j:[Lc/d/b/a/b/c;

    iput-object p10, p0, Lc/d/b/a/b/i/d;->k:[Lc/d/b/a/b/c;

    iput-boolean p11, p0, Lc/d/b/a/b/i/d;->l:Z

    iput p12, p0, Lc/d/b/a/b/i/d;->m:I

    iput-boolean p13, p0, Lc/d/b/a/b/i/d;->n:Z

    iput-object p14, p0, Lc/d/b/a/b/i/d;->o:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    const/4 p2, 0x6

    iput p2, p0, Lc/d/b/a/b/i/d;->b:I

    sget p2, Lc/d/b/a/b/d;->a:I

    iput p2, p0, Lc/d/b/a/b/i/d;->d:I

    iput p1, p0, Lc/d/b/a/b/i/d;->c:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc/d/b/a/b/i/d;->l:Z

    const/4 p1, 0x0

    iput-object p1, p0, Lc/d/b/a/b/i/d;->o:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 0
    .param p1    # Landroid/os/Parcel;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    invoke-static {p0, p1, p2}, Lc/d/b/a/b/i/c0;->a(Lc/d/b/a/b/i/d;Landroid/os/Parcel;I)V

    return-void
.end method
