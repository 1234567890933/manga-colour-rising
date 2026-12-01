.class public final Lc/d/b/a/e/a/pl;
.super Lc/d/b/a/b/i/k/a;
.source ""


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/e/a/pl;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:Ljava/lang/String;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public final c:Ljava/lang/String;

.field public final d:Lc/d/b/a/e/a/hs2;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public final e:Lc/d/b/a/e/a/ds2;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/ql;

    invoke-direct {v0}, Lc/d/b/a/e/a/ql;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/pl;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/ds2;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/pl;->b:Ljava/lang/String;

    iput-object p2, p0, Lc/d/b/a/e/a/pl;->c:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/pl;->d:Lc/d/b/a/e/a/hs2;

    iput-object p4, p0, Lc/d/b/a/e/a/pl;->e:Lc/d/b/a/e/a/ds2;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    const/16 v0, 0x4f45

    .line 1
    invoke-static {p1, v0}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result v0

    const/4 v1, 0x1

    .line 2
    iget-object v2, p0, Lc/d/b/a/e/a/pl;->b:Ljava/lang/String;

    const/4 v3, 0x0

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/4 v1, 0x2

    iget-object v2, p0, Lc/d/b/a/e/a/pl;->c:Ljava/lang/String;

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/4 v1, 0x3

    iget-object v2, p0, Lc/d/b/a/e/a/pl;->d:Lc/d/b/a/e/a/hs2;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    const/4 v1, 0x4

    iget-object v2, p0, Lc/d/b/a/e/a/pl;->e:Lc/d/b/a/e/a/ds2;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    .line 3
    invoke-static {p1, v0}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
