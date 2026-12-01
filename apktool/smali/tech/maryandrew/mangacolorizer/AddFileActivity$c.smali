.class public final Ltech/maryandrew/mangacolorizer/AddFileActivity$c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/AddFileActivity;->D(Landroid/content/Context;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$c;->b:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    sget p1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->g0:I

    add-int/lit8 p1, p1, 0x1

    sget-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    if-le p1, v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$c;->b:Landroid/content/Context;

    invoke-static {v0, p1}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->D(Landroid/content/Context;I)V

    return-void
.end method
