.class public Ltech/maryandrew/mangacolorizer/AddFileActivity$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/AddFileActivity;->onActivityResult(IILandroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Landroid/net/Uri;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/AddFileActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$a;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 2

    check-cast p1, Landroid/net/Uri;

    check-cast p2, Landroid/net/Uri;

    .line 1
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$a;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-static {v0, v1, p1}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->y(Ltech/maryandrew/mangacolorizer/AddFileActivity;Landroid/content/ContentResolver;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$a;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-static {v0, v1, p2}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->y(Ltech/maryandrew/mangacolorizer/AddFileActivity;Landroid/content/ContentResolver;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result p1

    return p1
.end method
